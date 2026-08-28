package com.example.convidaja.usecases;

import com.example.convidaja.entidades.Evento;
import com.example.convidaja.gateways.EventoGateway;

public class ApagarEventoUseCase {

    private final EventoGateway eventoGateway;

    public ApagarEventoUseCase(EventoGateway eventoGateway) {
        this.eventoGateway = eventoGateway;
    }

    public void executar(Long id) {
        Evento evento = eventoGateway.getEventoById(id);
        eventoGateway.deleteEventoById(evento.getId());
    }
}
