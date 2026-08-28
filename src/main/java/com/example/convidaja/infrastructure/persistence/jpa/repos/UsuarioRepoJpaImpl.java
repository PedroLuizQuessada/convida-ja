package com.example.convidaja.infrastructure.persistence.jpa.repos;

import com.example.convidaja.datasources.UsuarioDataSource;
import com.example.convidaja.dtos.UsuarioDto;
import com.example.convidaja.dtos.responses.UsuarioPageResponse;
import com.example.convidaja.enums.CampoOrdenacaoUsuarioEnum;
import com.example.convidaja.enums.TipoUsuarioEnum;
import com.example.convidaja.infrastructure.persistence.jpa.mappers.UsuarioJpaDtoMapper;
import com.example.convidaja.infrastructure.persistence.jpa.models.UsuarioJpa;
import jakarta.persistence.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
@Profile("jpa")
public class UsuarioRepoJpaImpl implements UsuarioDataSource {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private UsuarioJpaDtoMapper usuarioJpaDtoMapper;

    @Override
    public Long countByEmail(String email) {
        Query query = entityManager.createQuery("SELECT count(*) FROM UsuarioJpa usuario WHERE usuario.email = :email");
        query.setParameter("email", email);
        return (Long) query.getSingleResult();
    }

    @Override
    public Optional<UsuarioDto> getUsuarioByEmail(String email) {
        Query query = entityManager.createQuery("SELECT usuario FROM UsuarioJpa usuario WHERE usuario.email = :email");
        query.setParameter("email", email);
        try {
            UsuarioJpa usuarioJpa = (UsuarioJpa) query.getSingleResult();
            return Optional.of(usuarioJpaDtoMapper.toDto(usuarioJpa));
        }
        catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<UsuarioDto> getUsuarioById(Long id) {
        Query query = entityManager.createQuery("SELECT usuario FROM UsuarioJpa usuario WHERE usuario.id = :id");
        query.setParameter("id", id);
        try {
            UsuarioJpa usuarioJpa = (UsuarioJpa) query.getSingleResult();
            return Optional.of(usuarioJpaDtoMapper.toDto(usuarioJpa));
        }
        catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    @Transactional
    public UsuarioDto saveUsuario(UsuarioDto usuarioDto) {
        UsuarioJpa usuarioJpa = usuarioJpaDtoMapper.toJpa(usuarioDto);
        usuarioJpa = entityManager.merge(usuarioJpa);
        return usuarioJpaDtoMapper.toDto(usuarioJpa);
    }

    @Override
    @Transactional
    public void deleteUsuarioById(Long id) {
        UsuarioJpa usuario = entityManager.find(UsuarioJpa.class, id);
        if (usuario != null) {
            entityManager.remove(usuario);
        }
    }

    @Override
    public UsuarioPageResponse getUsuarios(Integer page, Integer size, String email, TipoUsuarioEnum tipo, CampoOrdenacaoUsuarioEnum campoOrdenacao, Boolean ord) {
        int offset = Math.max(0, page) * Math.max(1, size);

        StringBuilder jpql = new StringBuilder("SELECT usuario FROM UsuarioJpa usuario WHERE 1 = 1");
        StringBuilder jpqlCount = new StringBuilder("SELECT count(*) FROM UsuarioJpa usuario WHERE 1 = 1");

        if (email != null && !email.isBlank()) {
            jpql.append(" AND LOWER(usuario.email) LIKE :email");
            jpqlCount.append(" AND LOWER(usuario.email) LIKE :email");
        }

        if (tipo != null) {
            jpql.append(" AND usuario.tipo = :tipo");
            jpqlCount.append(" AND usuario.tipo = :tipo");
        }

        String ordTexto = "";
        if (!ord)
            ordTexto = "DESC";
        jpql.append(String.format(" ORDER BY usuario.%s ", campoOrdenacao.getNome())).append(ordTexto);

        TypedQuery<UsuarioJpa> query = entityManager.createQuery(jpql.toString(), UsuarioJpa.class)
                .setFirstResult(offset)
                .setMaxResults(size);
        TypedQuery<Long> queryCount = entityManager.createQuery(jpqlCount.toString(), Long.class);

        if (email != null && !email.isBlank()) {
            query.setParameter("email", "%" + email.toLowerCase() + "%");
            queryCount.setParameter("email", "%" + email.toLowerCase() + "%");
        }

        if (tipo != null) {
            query.setParameter("tipo", tipo);
            queryCount.setParameter("tipo", tipo);
        }

        Long totalElements = queryCount.getSingleResult();
        Long totalPages = (totalElements + size - 1) / size;

        return new UsuarioPageResponse(query.getResultList().stream().map(usuarioJpaDtoMapper::toResponse).toList(),
                totalElements,
                totalPages,
                page,
                size);
    }

    @Override
    @Transactional
    public void resetarTentativasLogin(String email) {
        Query query = entityManager.createQuery("UPDATE UsuarioJpa usuario SET usuario.tentativasLogin = 0, usuario.dataUltimaTentativaFalhaLogin = null WHERE usuario.email = :email");
        query.setParameter("email", email);
        query.executeUpdate();
    }

    @Override
    @Transactional
    public void incrementarTentativasLogin(String email) {
        Query query = entityManager.createQuery("UPDATE UsuarioJpa usuario SET usuario.tentativasLogin = COALESCE(usuario.tentativasLogin, 0) + 1, usuario.dataUltimaTentativaFalhaLogin = CURRENT_TIMESTAMP WHERE usuario.email = :email");
        query.setParameter("email", email);
        query.executeUpdate();
    }
}
