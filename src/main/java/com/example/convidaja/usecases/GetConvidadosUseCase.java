package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.GetConvidadosRequest;
import com.example.convidaja.dtos.responses.ConvidadoPageResponse;
import com.example.convidaja.gateways.ConvidadoGateway;

public class GetConvidadosUseCase {

    private final ConvidadoGateway convidadoGateway;

    public GetConvidadosUseCase(ConvidadoGateway convidadoGateway) {
        this.convidadoGateway = convidadoGateway;
    }

    public ConvidadoPageResponse executar(GetConvidadosRequest getConvidadosRequest) {
        return convidadoGateway.getConvidados(getConvidadosRequest.page(), getConvidadosRequest.size(),
                getConvidadosRequest.evento(), getConvidadosRequest.nome(), getConvidadosRequest.email(),
                getConvidadosRequest.confirmado(), getConvidadosRequest.dataResposta(), getConvidadosRequest.campoOrdenacao(),
                getConvidadosRequest.ord());
    }
}
