package com.example.convidaja.controllers;

import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.datasources.SolicitacaoDataSource;
import com.example.convidaja.datasources.UsuarioDataSource;
import com.example.convidaja.dtos.requests.ConsumirSolicitacaoRequest;
import com.example.convidaja.dtos.requests.CriarSolicitacaoTrocaSenhaUsuarioRequest;
import com.example.convidaja.dtos.responses.SolicitacaoTrocaSenhaUsuarioResponse;
import com.example.convidaja.dtos.responses.UsuarioResponse;
import com.example.convidaja.entidades.SolicitacaoTrocaSenhaUsuario;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.gateways.SolicitacaoGateway;
import com.example.convidaja.gateways.UsuarioGateway;
import com.example.convidaja.mappers.SolicitacaoMapper;
import com.example.convidaja.mappers.UsuarioMapper;
import com.example.convidaja.usecases.ApagarSolicitacoesVencidasUseCase;
import com.example.convidaja.usecases.CriarSolicitacaoTrocaSenhaUsuarioUseCase;
import com.example.convidaja.usecases.TrocarSenhaUsuarioUseCase;

public class SolicitacaoController {
    private final SolicitacaoDataSource solicitacaoDataSource;
    private final UsuarioDataSource usuarioDataSource;
    private final NotificacaoDataSource notificacaoDataSource;

    public SolicitacaoController(SolicitacaoDataSource solicitacaoDataSource, UsuarioDataSource usuarioDataSource, NotificacaoDataSource notificacaoDataSource) {
        this.solicitacaoDataSource = solicitacaoDataSource;
        this.usuarioDataSource = usuarioDataSource;
        this.notificacaoDataSource = notificacaoDataSource;
    }

    public SolicitacaoTrocaSenhaUsuarioResponse criarSolicitacaoTrocaSenhaUsuario(CriarSolicitacaoTrocaSenhaUsuarioRequest criarSolicitacaoTrocaSenhaUsuarioRequest) {
        SolicitacaoGateway solicitacaoGateway = new SolicitacaoGateway(solicitacaoDataSource);
        UsuarioGateway usuarioGateway = new UsuarioGateway(usuarioDataSource);
        NotificacaoGateway notificacaoGateway = new NotificacaoGateway(notificacaoDataSource);

        CriarSolicitacaoTrocaSenhaUsuarioUseCase useCase = new CriarSolicitacaoTrocaSenhaUsuarioUseCase(usuarioGateway, solicitacaoGateway, notificacaoGateway);
        SolicitacaoTrocaSenhaUsuario solicitacaoTrocaSenhaUsuario = useCase.executar(criarSolicitacaoTrocaSenhaUsuarioRequest);

        return SolicitacaoMapper.toResponse(solicitacaoTrocaSenhaUsuario);
    }

    public UsuarioResponse trocarSenhaUsuario(ConsumirSolicitacaoRequest consumirSolicitacaoRequest) {
        SolicitacaoGateway solicitacaoGateway = new SolicitacaoGateway(solicitacaoDataSource);
        UsuarioGateway usuarioGateway = new UsuarioGateway(usuarioDataSource);
        NotificacaoGateway notificacaoGateway = new NotificacaoGateway(notificacaoDataSource);

        TrocarSenhaUsuarioUseCase useCase = new TrocarSenhaUsuarioUseCase(solicitacaoGateway, usuarioGateway, notificacaoGateway);
        return UsuarioMapper.toResponse(useCase.executar(consumirSolicitacaoRequest));
    }

    public void apagarSolicitacoesVencidas() {
        SolicitacaoGateway solicitacaoGateway = new  SolicitacaoGateway(solicitacaoDataSource);
        ApagarSolicitacoesVencidasUseCase useCase = new ApagarSolicitacoesVencidasUseCase(solicitacaoGateway);

        useCase.executar();
    }
}
