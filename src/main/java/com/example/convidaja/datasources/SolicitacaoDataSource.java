package com.example.convidaja.datasources;

import com.example.convidaja.dtos.SolicitacaoDto;
import com.example.convidaja.dtos.SolicitacaoTrocaSenhaUsuarioDto;

import java.util.List;
import java.util.Optional;

public interface SolicitacaoDataSource {
    SolicitacaoTrocaSenhaUsuarioDto criarSolicitacaoTrocaSenhaUsuario(SolicitacaoTrocaSenhaUsuarioDto solicitacaoTrocaSenhaUsuarioDto);
    List<SolicitacaoDto> getSolicitacoesValidasByCodigoAndEmail(String codigo, String email);
    Optional<SolicitacaoTrocaSenhaUsuarioDto> getSolicitacaoTrocaSenhaUsuarioBySolicitacaoId(Long solicitacaoId);
    void consumirSolicitacao(SolicitacaoDto solicitacaoDto);
    void apagarSolicitacoesVencidas();
}
