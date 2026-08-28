package com.example.convidaja.controllers;

import com.example.convidaja.datasources.EventoDataSource;
import com.example.convidaja.dtos.requests.AtualizarEventoRequest;
import com.example.convidaja.dtos.requests.CriarEventoRequest;
import com.example.convidaja.dtos.requests.GetEventosRequest;
import com.example.convidaja.dtos.responses.EventoPageResponse;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.mappers.EventoMapper;
import com.example.convidaja.usecases.ApagarEventoUseCase;
import com.example.convidaja.usecases.AtualizarEventoUseCase;
import com.example.convidaja.usecases.CriarEventoUseCase;
import com.example.convidaja.usecases.GetEventosUseCase;

import java.time.LocalDateTime;
import java.util.List;

public class EventoController {

    private final EventoDataSource eventoDataSource;

    public EventoController(EventoDataSource eventoDataSource) {
        this.eventoDataSource = eventoDataSource;
    }

    public EventoResponse criarEvento(CriarEventoRequest criarEventoRequest) {
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);

        CriarEventoUseCase useCase = new CriarEventoUseCase(eventoGateway);
        Evento evento = useCase.executar(criarEventoRequest);

        return EventoMapper.toResponse(evento);
    }

    public EventoResponse atualizarEvento(Long id, AtualizarEventoRequest atualizarEventoRequest) {
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);

        AtualizarEventoUseCase useCase = new AtualizarEventoUseCase(eventoGateway);
        Evento evento = useCase.executar(id, atualizarEventoRequest);

        return EventoMapper.toResponse(evento);
    }

    public void apagarEvento(Long id) {
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);

        ApagarEventoUseCase useCase = new ApagarEventoUseCase(eventoGateway);
        useCase.executar(id);
    }

    public EventoPageResponse getEventos(GetEventosRequest getEventosRequest) {
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);

        GetEventosUseCase useCase = new GetEventosUseCase(eventoGateway);
        return useCase.executar(getEventosRequest);
    }

    public List<EventoResponse> getEventosByDate(LocalDateTime inicio, LocalDateTime fim) {
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);

        GetEventosUseCase useCase = new GetEventosUseCase(eventoGateway);
        return useCase.executar(inicio, fim);
    }
}
