package com.example.convidaja.usecases;

import com.example.convidaja.entidades.Evento;
import com.example.convidaja.gateways.EventoGateway;

public class GetEventoUseCase {

    private final EventoGateway eventoGateway;

    public GetEventoUseCase(EventoGateway eventoGateway) {
        this.eventoGateway = eventoGateway;
    }

    public Evento executar(Long eventoId) {
        return eventoGateway.getEventoById(eventoId);
    }
}
