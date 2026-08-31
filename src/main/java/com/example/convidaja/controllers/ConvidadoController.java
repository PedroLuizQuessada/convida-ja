package com.example.convidaja.controllers;

import com.example.convidaja.datasources.ArquivoConvidadosDataSource;
import com.example.convidaja.datasources.ConvidadoDataSource;
import com.example.convidaja.datasources.EventoDataSource;
import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.dtos.ArquivoDto;
import com.example.convidaja.dtos.requests.*;
import com.example.convidaja.dtos.responses.ConvidadoPageResponse;
import com.example.convidaja.dtos.responses.ConvidadoResponse;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.entidades.Convidado;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.gateways.ArquivoConvidadosGateway;
import com.example.convidaja.gateways.ConvidadoGateway;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.mappers.ConvidadoMapper;
import com.example.convidaja.mappers.EventoMapper;
import com.example.convidaja.usecases.*;

import java.io.ByteArrayInputStream;

public class ConvidadoController {

    private final ConvidadoDataSource convidadoDataSource;
    private final EventoDataSource eventoDataSource;
    private final NotificacaoDataSource notificacaoDataSource;
    private final ArquivoConvidadosDataSource arquivoConvidadosDataSource;

    public ConvidadoController(ConvidadoDataSource convidadoDataSource, EventoDataSource eventoDataSource, NotificacaoDataSource notificacaoDataSource, ArquivoConvidadosDataSource arquivoConvidadosDataSource) {
        this.convidadoDataSource = convidadoDataSource;
        this.eventoDataSource = eventoDataSource;
        this.notificacaoDataSource = notificacaoDataSource;
        this.arquivoConvidadosDataSource = arquivoConvidadosDataSource;
    }

    public EventoResponse getEvento(Long eventoId) {
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);

        GetEventoUseCase useCase = new GetEventoUseCase(eventoGateway);
        Evento evento = useCase.executar(eventoId);

        return EventoMapper.toResponse(evento);
    }

    public String getArquivoConvidadosExtensao() {
        ArquivoConvidadosGateway arquivoConvidadosGateway = new ArquivoConvidadosGateway(arquivoConvidadosDataSource);

        return arquivoConvidadosGateway.getArquivoConvidadosExtensao();
    }

    public String getArquivoConvidadosFormato() {
        ArquivoConvidadosGateway arquivoConvidadosGateway = new ArquivoConvidadosGateway(arquivoConvidadosDataSource);

        return arquivoConvidadosGateway.getArquivoConvidadosFormato();
    }

    public ArquivoDto adicionarConvidados(String conviteUrl, Long evento, ByteArrayInputStream file) {
        ArquivoConvidadosGateway arquivoConvidadosGateway = new ArquivoConvidadosGateway(arquivoConvidadosDataSource);
        ConvidadoGateway convidadoGateway = new ConvidadoGateway(convidadoDataSource);
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);
        NotificacaoGateway notificacaoGateway = new NotificacaoGateway(notificacaoDataSource);

        AdicionarConvidadosUseCase useCase = new AdicionarConvidadosUseCase(conviteUrl, arquivoConvidadosGateway, convidadoGateway, eventoGateway, notificacaoGateway);
        return useCase.executar(evento, file);
    }

    public ConvidadoResponse adicionarConvidado(String conviteUrl, AdicionarConvidadoRequest adicionarConvidadoRequest) {
        ConvidadoGateway convidadoGateway = new ConvidadoGateway(convidadoDataSource);
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);
        NotificacaoGateway notificacaoGateway = new NotificacaoGateway(notificacaoDataSource);

        AdicionarConvidadoUseCase useCase = new AdicionarConvidadoUseCase(conviteUrl, convidadoGateway, eventoGateway, notificacaoGateway);
        Convidado convidado = useCase.executar(adicionarConvidadoRequest);

        return ConvidadoMapper.toResponse(convidado);
    }

    public ConvidadoResponse atualizarConvidado(Long id, AtualizarConvidadoRequest atualizarConvidadoRequest) {
        ConvidadoGateway convidadoGateway = new ConvidadoGateway(convidadoDataSource);

        AtualizarConvidadoUseCase useCase = new AtualizarConvidadoUseCase(convidadoGateway);
        Convidado convidado = useCase.executar(id, atualizarConvidadoRequest);

        return ConvidadoMapper.toResponse(convidado);
    }

    public ConvidadoPageResponse getConvidados(GetConvidadosRequest getConvidadosRequest) {
        ConvidadoGateway convidadoGateway = new ConvidadoGateway(convidadoDataSource);

        GetConvidadosUseCase useCase = new GetConvidadosUseCase(convidadoGateway);
        return useCase.executar(getConvidadosRequest);
    }

    public void removerConvidado(RemoverConvidadoRequest removerConvidadoRequest) {
        ConvidadoGateway convidadoGateway = new ConvidadoGateway(convidadoDataSource);
        EventoGateway eventoGateway = new EventoGateway(eventoDataSource);
        NotificacaoGateway notificacaoGateway = new NotificacaoGateway(notificacaoDataSource);

        RemoverConvidadoUseCase useCase = new RemoverConvidadoUseCase(convidadoGateway, eventoGateway, notificacaoGateway);
        useCase.executar(removerConvidadoRequest);
    }

    public void notificarConvidado(String conviteUrl, NotificarConvidadoRequest notificarConvidadoRequest) {
        NotificacaoGateway notificacaoGateway = new NotificacaoGateway(notificacaoDataSource);

        NotificarConvidadoUseCase useCase = new NotificarConvidadoUseCase(conviteUrl, notificacaoGateway);
        useCase.executar(notificarConvidadoRequest);
    }

    public ArquivoDto gerarArquivoConvidados(Long eventoId) {
        ConvidadoGateway convidadoGateway = new ConvidadoGateway(convidadoDataSource);
        ArquivoConvidadosGateway arquivoConvidadosGateway = new ArquivoConvidadosGateway(arquivoConvidadosDataSource);

        GerarArquivoConvidadosUseCase useCase = new GerarArquivoConvidadosUseCase(convidadoGateway, arquivoConvidadosGateway);
        return useCase.executar(eventoId);
    }
}
