package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.GetEventosRequest;
import com.example.convidaja.dtos.responses.EventoPageResponse;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.gateways.EventoGateway;

import java.time.LocalDateTime;
import java.util.List;

public class GetEventosUseCase {

    private final EventoGateway eventoGateway;

    public GetEventosUseCase(EventoGateway eventoGateway) {
        this.eventoGateway = eventoGateway;
    }

    public EventoPageResponse executar(GetEventosRequest getEventosRequest) {
        return eventoGateway.getEventos(getEventosRequest.page(),
                getEventosRequest.size(),
                getEventosRequest.nome(),
                getEventosRequest.dataInicio(),
                getEventosRequest.dataFim(),
                getEventosRequest.endereco(),
                getEventosRequest.campoOrdenacao(),
                getEventosRequest.ord());
    }

    public List<EventoResponse> executar(LocalDateTime inicio, LocalDateTime fim) {
        return eventoGateway.getEventosByDate(inicio, fim);
    }
}
