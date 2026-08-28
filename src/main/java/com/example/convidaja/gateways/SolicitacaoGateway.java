package com.example.convidaja.gateways;

import com.example.convidaja.datasources.SolicitacaoDataSource;
import com.example.convidaja.dtos.SolicitacaoDto;
import com.example.convidaja.dtos.SolicitacaoTrocaSenhaUsuarioDto;
import com.example.convidaja.entidades.Solicitacao;
import com.example.convidaja.entidades.SolicitacaoTrocaSenhaUsuario;
import com.example.convidaja.exceptions.NaoEncontradoException;
import com.example.convidaja.mappers.SolicitacaoMapper;

import java.util.List;
import java.util.Optional;

public class SolicitacaoGateway {
    private final SolicitacaoDataSource solicitacaoDataSource;

    public SolicitacaoGateway(SolicitacaoDataSource solicitacaoDataSource) {
        this.solicitacaoDataSource = solicitacaoDataSource;
    }

    public SolicitacaoTrocaSenhaUsuario criarSolicitacaoTrocaSenhaUsuario(SolicitacaoTrocaSenhaUsuarioDto solicitacaoTrocaSenhaUsuarioDto) {
        SolicitacaoTrocaSenhaUsuarioDto solicitacaoTrocaSenhaUsuarioDtoCriada =
                solicitacaoDataSource.criarSolicitacaoTrocaSenhaUsuario(solicitacaoTrocaSenhaUsuarioDto);
        return SolicitacaoMapper.toEntidade(solicitacaoTrocaSenhaUsuarioDtoCriada);
    }

    public List<Solicitacao> getSolicitacoesByCodigoAndEmail(String codigo, String email) {
        return solicitacaoDataSource.getSolicitacoesValidasByCodigoAndEmail(codigo, email).stream().map(SolicitacaoMapper::toEntidade).toList();
    }

    public SolicitacaoTrocaSenhaUsuario getSolicitacaoTrocaSenhaUsuarioBySolicitacaoId(Long id) {
        Optional<SolicitacaoTrocaSenhaUsuarioDto> optionalSolicitacaoTrocaSenhaUsuarioDto =
                solicitacaoDataSource.getSolicitacaoTrocaSenhaUsuarioBySolicitacaoId(id);
        if (optionalSolicitacaoTrocaSenhaUsuarioDto.isEmpty())
            throw new NaoEncontradoException(String.format("Solicitação de troca de senha %d não encontrado.", id));
        return SolicitacaoMapper.toEntidade(optionalSolicitacaoTrocaSenhaUsuarioDto.get());
    }

    public void consumirSolicitacao(SolicitacaoDto solicitacaoDto) {
        solicitacaoDataSource.consumirSolicitacao(solicitacaoDto);
    }

    public void apagarSolicitacoesVencidas() {
        solicitacaoDataSource.apagarSolicitacoesVencidas();
    }
}
