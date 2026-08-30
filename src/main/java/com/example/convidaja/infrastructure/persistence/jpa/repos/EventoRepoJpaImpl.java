package com.example.convidaja.infrastructure.persistence.jpa.repos;

import com.example.convidaja.datasources.EventoDataSource;
import com.example.convidaja.dtos.EventoDto;
import com.example.convidaja.dtos.responses.EventoPageResponse;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.enums.CampoOrdenacaoEventoEnum;
import com.example.convidaja.infrastructure.persistence.jpa.mappers.EventoJpaDtoMapper;
import com.example.convidaja.infrastructure.persistence.jpa.models.EventoJpa;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
@Profile("jpa")
public class EventoRepoJpaImpl implements EventoDataSource {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private EventoJpaDtoMapper eventoJpaDtoMapper;

    @Override
    @Transactional
    public EventoDto saveEvento(EventoDto eventoDto) {
        EventoJpa eventoJpa = eventoJpaDtoMapper.toJpa(eventoDto);
        eventoJpa = entityManager.merge(eventoJpa);
        return eventoJpaDtoMapper.toDto(eventoJpa);
    }

    @Override
    public Optional<EventoDto> getEventoById(Long id) {
        Query query = entityManager.createQuery("SELECT evento FROM EventoJpa evento WHERE evento.id = :id");
        query.setParameter("id", id);
        try {
            EventoJpa eventoJpa = (EventoJpa) query.getSingleResult();
            return Optional.of(eventoJpaDtoMapper.toDto(eventoJpa));
        }
        catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    @Transactional
    public void deleteEventoById(Long id) {
        EventoJpa evento = entityManager.find(EventoJpa.class, id);
        if (evento != null) {
            entityManager.remove(evento);

            Query query = entityManager.createQuery("DELETE FROM ConvidadoJpa convidado WHERE convidado.evento = :eventoId");
            query.setParameter("eventoId", id);
            query.executeUpdate();
        }
    }

    @Override
    public EventoPageResponse getEventos(Integer page, Integer size, String nome, LocalDate dataInicio, LocalDate dataFim, String endereco, CampoOrdenacaoEventoEnum campoOrdenacao, Boolean ord) {
        int offset = Math.max(0, page) * Math.max(1, size);

        StringBuilder jpql = new StringBuilder("SELECT evento FROM EventoJpa evento WHERE 1 = 1");
        StringBuilder jpqlCount = new StringBuilder("SELECT count(*) FROM EventoJpa evento WHERE 1 = 1");

        if (nome != null && !nome.isBlank()) {
            jpql.append(" AND LOWER(evento.nome) LIKE :nome");
            jpqlCount.append(" AND LOWER(evento.nome) LIKE :nome");
        }

        if (dataInicio != null) {
            jpql.append(" AND evento.dataInicio >= :dataInicioStart AND evento.dataInicio <= :dataInicioEnd");
            jpqlCount.append(" AND evento.dataInicio >= :dataInicioStart AND evento.dataInicio <= :dataInicioEnd");
        }

        if (dataFim != null) {
            jpql.append(" AND evento.dataFim >= :dataFimStart AND evento.dataFim <= :dataFimEnd");
            jpqlCount.append(" AND evento.dataFim >= :dataFimStart AND evento.dataFim <= :dataFimEnd");
        }

        if (endereco != null && !endereco.isBlank()) {
            jpql.append(" AND LOWER(evento.endereco) LIKE :endereco");
            jpqlCount.append(" AND LOWER(evento.endereco) LIKE :endereco");
        }

        String ordTexto = "";
        if (!ord)
            ordTexto = "DESC";
        jpql.append(String.format(" ORDER BY evento.%s ", campoOrdenacao.getNome())).append(ordTexto);

        TypedQuery<EventoJpa> query = entityManager.createQuery(jpql.toString(), EventoJpa.class)
                .setFirstResult(offset)
                .setMaxResults(size);
        TypedQuery<Long> queryCount = entityManager.createQuery(jpqlCount.toString(), Long.class);

        if (nome != null && !nome.isBlank()) {
            query.setParameter("nome", "%" + nome.toLowerCase() + "%");
            queryCount.setParameter("nome", "%" + nome.toLowerCase() + "%");
        }

        if (dataInicio != null) {
            LocalDateTime inicio = dataInicio.atStartOfDay();
            LocalDateTime fim = dataInicio.plusDays(1).atStartOfDay();

            query.setParameter("dataInicioStart", inicio);
            query.setParameter("dataInicioEnd", fim);
            queryCount.setParameter("dataInicioStart", inicio);
            queryCount.setParameter("dataInicioEnd", fim);
        }

        if (dataFim != null) {
            LocalDateTime inicio = dataFim.atStartOfDay();
            LocalDateTime fim = dataFim.plusDays(1).atStartOfDay();

            query.setParameter("dataFimStart", inicio);
            query.setParameter("dataFimEnd", fim);
            queryCount.setParameter("dataFimStart", inicio);
            queryCount.setParameter("dataFimEnd", fim);
        }

        if (endereco != null && !endereco.isBlank()) {
            query.setParameter("endereco", "%" + endereco.toLowerCase() + "%");
            queryCount.setParameter("endereco", "%" + endereco.toLowerCase() + "%");
        }

        Long totalElements = queryCount.getSingleResult();
        Long totalPages = (totalElements + size - 1) / size;

        return new EventoPageResponse(query.getResultList().stream().map(eventoJpaDtoMapper::toResponse).toList(),
                totalElements,
                totalPages,
                page,
                size);
    }

    @Override
    public List<EventoResponse> getEventosByDate(LocalDateTime inicio, LocalDateTime fim) {
        TypedQuery<EventoJpa> query = entityManager.createQuery("SELECT evento FROM EventoJpa evento WHERE evento.dataInicio >= :inicio AND evento.dataInicio <= :fim", EventoJpa.class);
        query.setParameter("inicio", inicio);
        query.setParameter("fim", fim);
        return query.getResultList().stream().map(eventoJpaDtoMapper::toResponse).toList();
    }
}
