package com.example.convidaja.controllers;

import com.example.convidaja.datasources.ConvidadoDataSource;
import com.example.convidaja.datasources.EventoDataSource;
import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.dtos.requests.ResponderConviteRequest;
import com.example.convidaja.dtos.responses.ConvidadoResponse;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.entidades.Convidado;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.gateways.ConvidadoGateway;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.mappers.ConvidadoMapper;
import com.example.convidaja.mappers.EventoMapper;
import com.example.convidaja.usecases.GetConvidadoByIdAndEmailUseCase;
import com.example.convidaja.usecases.GetEventoUseCase;
import com.example.convidaja.usecases.ResponderConviteUseCase;

public class ConviteController {

    private final ConvidadoDataSource convidadoDataSource;
    private final EventoDataSource eventoDataSource;
    private final NotificacaoDataSource notificacaoDataSource;

    public ConviteController(ConvidadoDataSource convidadoDataSource, EventoDataSource eventoDataSource, NotificacaoDataSource notificacaoDataSource) {
        this.convidadoDataSource = convidadoDataSource;
        this.eventoDataSource = eventoDataSource;
        this.notificacaoDataSource = notificacaoDataSource;
    }

    public EventoResponse getEvento(Long eventoId) {
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);

        GetEventoUseCase useCase = new GetEventoUseCase(eventoGateway);
        Evento evento = useCase.executar(eventoId);

        return EventoMapper.toResponse(evento);
    }

    public ConvidadoResponse getConvidadoByIdAndEmail(Long convidadoId, String convidadoEmail) {
        ConvidadoGateway eventoGateway = new ConvidadoGateway(convidadoDataSource);

        GetConvidadoByIdAndEmailUseCase useCase = new GetConvidadoByIdAndEmailUseCase(eventoGateway);
        Convidado convidado = useCase.executar(convidadoId, convidadoEmail);

        return ConvidadoMapper.toResponse(convidado);
    }

    public void responderConvite(ResponderConviteRequest responderConviteRequest) {
        ConvidadoGateway convidadoGateway = new ConvidadoGateway(convidadoDataSource);
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);
        NotificacaoGateway notificacaoGateway = new NotificacaoGateway(notificacaoDataSource);

        ResponderConviteUseCase useCase = new ResponderConviteUseCase(convidadoGateway, eventoGateway, notificacaoGateway);
        useCase.executar(responderConviteRequest);
    }

}
