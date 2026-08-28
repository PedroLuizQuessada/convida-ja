package com.example.convidaja.infrastructure.persistence.jpa.repos;

import com.example.convidaja.datasources.ConvidadoDataSource;
import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.dtos.responses.ConvidadoPageResponse;
import com.example.convidaja.enums.CampoOrdenacaoConvidadoEnum;
import com.example.convidaja.infrastructure.persistence.jpa.mappers.ConvidadoJpaDtoMapper;
import com.example.convidaja.infrastructure.persistence.jpa.models.ConvidadoJpa;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Repository
@Profile("jpa")
public class ConvidadoRepoJpaImpl implements ConvidadoDataSource {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private ConvidadoJpaDtoMapper convidadoJpaDtoMapper;

    @Override
    @Transactional
    public ConvidadoDto saveConvidado(ConvidadoDto convidadoDto) {
        ConvidadoJpa convidadoJpa = convidadoJpaDtoMapper.toJpa(convidadoDto);
        convidadoJpa = entityManager.merge(convidadoJpa);
        return convidadoJpaDtoMapper.toDto(convidadoJpa);
    }

    @Override
    @Transactional
    public void deleteConvidadoById(Long id) {
        ConvidadoJpa convidado = entityManager.find(ConvidadoJpa.class, id);
        if (convidado != null) {
            entityManager.remove(convidado);
        }
    }

    @Override
    public ConvidadoPageResponse getConvidados(Integer page, Integer size, Long evento, String nome, String email, Boolean confirmado, LocalDate dataResposta, CampoOrdenacaoConvidadoEnum campoOrdenacao, Boolean ord) {
        int offset = Math.max(0, page) * Math.max(1, size);

        StringBuilder jpql = new StringBuilder("SELECT convidado FROM ConvidadoJpa convidado WHERE convidado.evento = :evento");
        StringBuilder jpqlCount = new StringBuilder("SELECT count(*) FROM ConvidadoJpa convidado WHERE convidado.evento = :evento");

        if (nome != null && !nome.isBlank()) {
            jpql.append(" AND LOWER(convidado.nome) LIKE :nome");
            jpqlCount.append(" AND LOWER(convidado.nome) LIKE :nome");
        }

        if (email != null && !email.isBlank()) {
            jpql.append(" AND LOWER(convidado.email) LIKE :email");
            jpqlCount.append(" AND LOWER(convidado.email) LIKE :email");
        }

        if (confirmado != null) {
            if (confirmado) {
                jpql.append(" AND convidado.confirmado = :confirmado");
                jpqlCount.append(" AND convidado.confirmado = :confirmado");
            }
            else {
                jpql.append(" AND (convidado.confirmado = :confirmado OR convidado.confirmado IS NULL)");
                jpqlCount.append(" AND (convidado.confirmado = :confirmado OR convidado.confirmado IS NULL)");
            }
        }

        if (dataResposta != null) {
            jpql.append(" AND convidado.dataresposta >= :inicio AND convidado.dataresposta <= :fim");
            jpqlCount.append(" AND convidado.dataresposta >= :inicio AND convidado.dataresposta <= :fim");
        }

        String ordTexto = "";
        if (!ord)
            ordTexto = "DESC";
        jpql.append(String.format(" ORDER BY convidado.%s ", campoOrdenacao.getNome())).append(ordTexto);

        TypedQuery<ConvidadoJpa> query = entityManager.createQuery(jpql.toString(), ConvidadoJpa.class)
                .setFirstResult(offset)
                .setMaxResults(size);
        TypedQuery<Long> queryCount = entityManager.createQuery(jpqlCount.toString(), Long.class);

        query.setParameter("evento", evento);
        queryCount.setParameter("evento", evento);

        if (nome != null && !nome.isBlank()) {
            query.setParameter("nome", "%" + nome.toLowerCase() + "%");
            queryCount.setParameter("nome", "%" + nome.toLowerCase() + "%");
        }

        if (email != null && !email.isBlank()) {
            query.setParameter("email", "%" + email.toLowerCase() + "%");
            queryCount.setParameter("email", "%" + email.toLowerCase() + "%");
        }

        if (confirmado != null) {
            query.setParameter("confirmado", confirmado);
            queryCount.setParameter("confirmado", confirmado);
        }

        if (dataResposta != null) {
            LocalDateTime inicio = dataResposta.atStartOfDay();
            LocalDateTime fim = dataResposta.plusDays(1).atStartOfDay();

            query.setParameter("inicio", inicio);
            query.setParameter("fim", fim);
            queryCount.setParameter("inicio", inicio);
            queryCount.setParameter("fim", fim);
        }

        Long totalElements = queryCount.getSingleResult();
        Long totalPages = (totalElements + size - 1) / size;

        return new ConvidadoPageResponse(query.getResultList().stream().map(convidadoJpaDtoMapper::toResponse).toList(),
                totalElements,
                totalPages,
                page,
                size);
    }

    @Override
    public Long countByEventoIdAndEmail(Long eventoId, String email) {
        Query query = entityManager.createQuery("SELECT count(*) FROM ConvidadoJpa convidado WHERE convidado.evento = :eventoId AND convidado.email = :email");
        query.setParameter("eventoId", eventoId);
        query.setParameter("email", email);
        return (Long) query.getSingleResult();
    }

    @Override
    public Long countByEventoId(Long eventoId) {
        Query query = entityManager.createQuery("SELECT count(*) FROM ConvidadoJpa convidado WHERE convidado.evento = :eventoId");
        query.setParameter("eventoId", eventoId);
        return (Long) query.getSingleResult();
    }

    @Override
    public Optional<ConvidadoDto> getConvidadoById(Long id) {
        Query query = entityManager.createQuery("SELECT convidado FROM ConvidadoJpa convidado WHERE convidado.id = :id");
        query.setParameter("id", id);
        try {
            ConvidadoJpa convidadoJpa = (ConvidadoJpa) query.getSingleResult();
            return Optional.of(convidadoJpaDtoMapper.toDto(convidadoJpa));
        }
        catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<ConvidadoDto> getConvidadoByIdAndEmail(Long id, String email) {
        Query query = entityManager.createQuery("SELECT convidado FROM ConvidadoJpa convidado WHERE convidado.id = :id AND convidado.email = :email");
        query.setParameter("id", id);
        query.setParameter("email", email);
        try {
            ConvidadoJpa convidadoJpa = (ConvidadoJpa) query.getSingleResult();
            return Optional.of(convidadoJpaDtoMapper.toDto(convidadoJpa));
        }
        catch (NoResultException e) {
            return Optional.empty();
        }
    }
}
