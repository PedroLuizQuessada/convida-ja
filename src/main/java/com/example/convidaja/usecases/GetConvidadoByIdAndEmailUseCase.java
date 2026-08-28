package com.example.convidaja.usecases;

import com.example.convidaja.entidades.Convidado;
import com.example.convidaja.gateways.ConvidadoGateway;

public class GetConvidadoByIdAndEmailUseCase {

    private final ConvidadoGateway convidadoGateway;

    public GetConvidadoByIdAndEmailUseCase(ConvidadoGateway convidadoGateway) {
        this.convidadoGateway = convidadoGateway;
    }

    public Convidado executar(Long id, String email){
        return convidadoGateway.getConvidadoByIdAndEmail(id, email);
    }
}
