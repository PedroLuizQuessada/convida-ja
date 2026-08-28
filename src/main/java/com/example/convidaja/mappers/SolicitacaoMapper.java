package com.example.convidaja.mappers;

import com.example.convidaja.dtos.SolicitacaoDto;
import com.example.convidaja.dtos.SolicitacaoTrocaSenhaUsuarioDto;
import com.example.convidaja.dtos.responses.SolicitacaoResponse;
import com.example.convidaja.dtos.responses.SolicitacaoTrocaSenhaUsuarioResponse;
import com.example.convidaja.entidades.Solicitacao;
import com.example.convidaja.entidades.SolicitacaoTrocaSenhaUsuario;
import com.example.convidaja.entidades.Usuario;

import java.util.Objects;

public class SolicitacaoMapper {
    private SolicitacaoMapper() {}

    public static SolicitacaoTrocaSenhaUsuario toEntidade(Solicitacao solicitacao, Usuario usuario) {
        return new SolicitacaoTrocaSenhaUsuario(null, usuario.getSenha(), solicitacao, usuario);
    }

    public static SolicitacaoTrocaSenhaUsuario toEntidade(SolicitacaoTrocaSenhaUsuarioDto solicitacaoTrocaSenhaUsuarioDto) {
        return new SolicitacaoTrocaSenhaUsuario(solicitacaoTrocaSenhaUsuarioDto.id(), solicitacaoTrocaSenhaUsuarioDto.novaSenha(),
                Objects.isNull(solicitacaoTrocaSenhaUsuarioDto.solicitacaoDto()) ? null : toEntidade(solicitacaoTrocaSenhaUsuarioDto.solicitacaoDto()),
                Objects.isNull(solicitacaoTrocaSenhaUsuarioDto.usuarioDto()) ? null : UsuarioMapper.toEntidade(solicitacaoTrocaSenhaUsuarioDto.usuarioDto()));
    }

    public static SolicitacaoTrocaSenhaUsuarioDto toDto(SolicitacaoTrocaSenhaUsuario solicitacaoTrocaSenhaUsuario) {
        return new  SolicitacaoTrocaSenhaUsuarioDto(solicitacaoTrocaSenhaUsuario.getId(), solicitacaoTrocaSenhaUsuario.getNovaSenha(),
                Objects.isNull(solicitacaoTrocaSenhaUsuario.getSolicitacao()) ? null : toDto(solicitacaoTrocaSenhaUsuario.getSolicitacao()),
                Objects.isNull(solicitacaoTrocaSenhaUsuario.getUsuario()) ? null : UsuarioMapper.toDto(solicitacaoTrocaSenhaUsuario.getUsuario()));
    }

    public static SolicitacaoTrocaSenhaUsuarioResponse toResponse(SolicitacaoTrocaSenhaUsuario solicitacaoTrocaSenhaUsuario) {
        return new SolicitacaoTrocaSenhaUsuarioResponse(solicitacaoTrocaSenhaUsuario.getId(),
                Objects.isNull(solicitacaoTrocaSenhaUsuario.getSolicitacao()) ? null : toResponse(solicitacaoTrocaSenhaUsuario.getSolicitacao(),
                        Objects.isNull(solicitacaoTrocaSenhaUsuario.getUsuario()) ? null : solicitacaoTrocaSenhaUsuario.getUsuario().getEmail()),
                solicitacaoTrocaSenhaUsuario.getUsuario().getId());
    }

    public static Solicitacao toEntidade(SolicitacaoDto solicitacaoDto) {
        return new Solicitacao(solicitacaoDto.id(), solicitacaoDto.email(), solicitacaoDto.codigo(),
                solicitacaoDto.validade(), solicitacaoDto.consumida());
    }

    public static SolicitacaoDto toDto(Solicitacao solicitacao) {
        return new SolicitacaoDto(solicitacao.getId(), solicitacao.getEmail(), solicitacao.getCodigo(),
                solicitacao.getValidade(), solicitacao.getConsumida());
    }

    private static SolicitacaoResponse toResponse(Solicitacao solicitacao, String email) {
        return new SolicitacaoResponse(solicitacao.getId(), solicitacao.getValidade(),
                solicitacao.getConsumida(), email);
    }
}
