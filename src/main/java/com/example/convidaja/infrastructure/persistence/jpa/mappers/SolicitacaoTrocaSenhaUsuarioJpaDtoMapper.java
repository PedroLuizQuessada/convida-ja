package com.example.convidaja.infrastructure.persistence.jpa.mappers;

import com.example.convidaja.dtos.SolicitacaoTrocaSenhaUsuarioDto;
import com.example.convidaja.infrastructure.persistence.jpa.models.SolicitacaoTrocaSenhaUsuarioJpa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
@Profile("jpa")
public class SolicitacaoTrocaSenhaUsuarioJpaDtoMapper {

    @Autowired
    private SolicitacaoJpaDtoMapper solicitacaoJpaDtoMapper;

    @Autowired
    private UsuarioJpaDtoMapper usuarioJpaDtoMapper;

    public SolicitacaoTrocaSenhaUsuarioJpa toJpa(SolicitacaoTrocaSenhaUsuarioDto solicitacaoTrocaSenhaUsuarioDto) {
        return new SolicitacaoTrocaSenhaUsuarioJpa(solicitacaoTrocaSenhaUsuarioDto.id(), solicitacaoTrocaSenhaUsuarioDto.novaSenha(),
                Objects.isNull(solicitacaoTrocaSenhaUsuarioDto.solicitacaoDto()) ? null :
                        solicitacaoJpaDtoMapper.toJpa(solicitacaoTrocaSenhaUsuarioDto.solicitacaoDto()),
                Objects.isNull(solicitacaoTrocaSenhaUsuarioDto.usuarioDto()) ? null :
                        usuarioJpaDtoMapper.toJpa(solicitacaoTrocaSenhaUsuarioDto.usuarioDto()));
    }

    public SolicitacaoTrocaSenhaUsuarioDto toDto(SolicitacaoTrocaSenhaUsuarioJpa solicitacaoTrocaSenhaUsuarioJpa) {
        return new SolicitacaoTrocaSenhaUsuarioDto(solicitacaoTrocaSenhaUsuarioJpa.getId(), solicitacaoTrocaSenhaUsuarioJpa.getNovaSenha(),
                Objects.isNull(solicitacaoTrocaSenhaUsuarioJpa.getSolicitacao()) ? null :
                        solicitacaoJpaDtoMapper.toDto(solicitacaoTrocaSenhaUsuarioJpa.getSolicitacao()),
                Objects.isNull(solicitacaoTrocaSenhaUsuarioJpa.getUsuario()) ? null :
                        usuarioJpaDtoMapper.toDto(solicitacaoTrocaSenhaUsuarioJpa.getUsuario()));
    }
}
