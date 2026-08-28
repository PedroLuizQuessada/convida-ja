package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.CriarEventoRequest;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.mappers.EventoMapper;

public class CriarEventoUseCase {

    private final EventoGateway eventoGateway;

    public CriarEventoUseCase(EventoGateway eventoGateway) {
        this.eventoGateway = eventoGateway;
    }

    public Evento executar(CriarEventoRequest criarEventoRequest) {
        Evento evento = EventoMapper.toEntidade(criarEventoRequest);
        return eventoGateway.saveEvento(EventoMapper.toDto(evento));
    }
}
