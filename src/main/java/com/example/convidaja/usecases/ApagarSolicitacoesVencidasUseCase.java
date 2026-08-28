package com.example.convidaja.usecases;

import com.example.convidaja.gateways.SolicitacaoGateway;

public class ApagarSolicitacoesVencidasUseCase {
    private final SolicitacaoGateway solicitacaoGateway;

    public ApagarSolicitacoesVencidasUseCase(SolicitacaoGateway solicitacaoGateway) {
        this.solicitacaoGateway = solicitacaoGateway;
    }

    public void executar() {
        solicitacaoGateway.apagarSolicitacoesVencidas();
    }
}
