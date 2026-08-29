package com.example.convidaja.infrastructure.persistence.jpa.repos;

import com.example.convidaja.datasources.SolicitacaoDataSource;
import com.example.convidaja.dtos.SolicitacaoDto;
import com.example.convidaja.dtos.SolicitacaoTrocaSenhaUsuarioDto;
import com.example.convidaja.infrastructure.persistence.jpa.mappers.SolicitacaoJpaDtoMapper;
import com.example.convidaja.infrastructure.persistence.jpa.mappers.SolicitacaoTrocaSenhaUsuarioJpaDtoMapper;
import com.example.convidaja.infrastructure.persistence.jpa.models.SolicitacaoJpa;
import com.example.convidaja.infrastructure.persistence.jpa.models.SolicitacaoTrocaSenhaUsuarioJpa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@Profile("jpa")
public class SolicitacaoRepoJpaImpl implements SolicitacaoDataSource {

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    private SolicitacaoJpaDtoMapper solicitacaoJpaDtoMapper;

    @Autowired
    private SolicitacaoTrocaSenhaUsuarioJpaDtoMapper solicitacaoTrocaSenhaUsuarioJpaDtoMapper;

    @Override
    @Transactional
    public SolicitacaoTrocaSenhaUsuarioDto criarSolicitacaoTrocaSenhaUsuario(SolicitacaoTrocaSenhaUsuarioDto solicitacaoTrocaSenhaUsuarioDto) {
        SolicitacaoTrocaSenhaUsuarioJpa solicitacaoTrocaSenhaUsuarioJpa = solicitacaoTrocaSenhaUsuarioJpaDtoMapper.toJpa(solicitacaoTrocaSenhaUsuarioDto);
        solicitacaoTrocaSenhaUsuarioJpa = entityManager.merge(solicitacaoTrocaSenhaUsuarioJpa);
        return solicitacaoTrocaSenhaUsuarioJpaDtoMapper.toDto(solicitacaoTrocaSenhaUsuarioJpa);
    }

    @Override
    public List<SolicitacaoDto> getSolicitacoesValidasByCodigoAndEmail(String codigo, String email) {
        Query query = entityManager.createQuery("SELECT solicitacao FROM SolicitacaoJpa solicitacao WHERE solicitacao.consumida = false AND solicitacao.validade > NOW() AND solicitacao.codigo = :codigo AND solicitacao.email = :email");
        query.setParameter("codigo", codigo);
        query.setParameter("email", email);
        try {
            List<SolicitacaoJpa> solicitacaoJpaList = query.getResultList().stream().toList();
            return solicitacaoJpaList.stream().map(solicitacaoJpa -> solicitacaoJpaDtoMapper.toDto(solicitacaoJpa)).collect(Collectors.toList());
        }
        catch (NoResultException e) {
            return List.of();
        }
    }

    @Override
    public Optional<SolicitacaoTrocaSenhaUsuarioDto> getSolicitacaoTrocaSenhaUsuarioBySolicitacaoId(Long solicitacaoId) {
        Query query = entityManager.createQuery("SELECT solicitacaoTrocaSenhaUsuario FROM SolicitacaoTrocaSenhaUsuarioJpa solicitacaoTrocaSenhaUsuario WHERE solicitacaoTrocaSenhaUsuario.solicitacao.id = :id");
        query.setParameter("id", solicitacaoId);
        try {
            SolicitacaoTrocaSenhaUsuarioJpa solicitacaoTrocaSenhaUsuarioJpa = (SolicitacaoTrocaSenhaUsuarioJpa) query.getSingleResult();
            return Optional.of(solicitacaoTrocaSenhaUsuarioJpaDtoMapper.toDto(solicitacaoTrocaSenhaUsuarioJpa));
        }
        catch (NoResultException e) {
            return Optional.empty();
        }
    }

    @Override
    @Transactional
    public void consumirSolicitacao(SolicitacaoDto solicitacaoDto) {
        SolicitacaoJpa solicitacao = solicitacaoJpaDtoMapper.toJpa(solicitacaoDto);
        entityManager.merge(solicitacao);
    }

    @Override
    @Transactional
    public void apagarSolicitacoesVencidas() {
        Query query = entityManager.createQuery("DELETE FROM SolicitacaoTrocaSenhaUsuarioJpa solicitacaoTrocaSenhaUsuario WHERE solicitacaoTrocaSenhaUsuario.solicitacao.validade < CURRENT_TIMESTAMP");
        query.executeUpdate();
        query = entityManager.createQuery("DELETE FROM SolicitacaoJpa solicitacaoJpa WHERE solicitacaoJpa.validade < CURRENT_TIMESTAMP");
        query.executeUpdate();
    }
}
