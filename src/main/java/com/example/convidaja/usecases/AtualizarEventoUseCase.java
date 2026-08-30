package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.AtualizarEventoRequest;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.mappers.EventoMapper;

public class AtualizarEventoUseCase {

    private final EventoGateway eventoGateway;

    public AtualizarEventoUseCase(EventoGateway eventoGateway) {
        this.eventoGateway = eventoGateway;
    }

    public Evento executar(Long id, AtualizarEventoRequest atualizarEventoRequest) {
        Evento evento = eventoGateway.getEventoById(id);

        String mensagemErro = "";

        try {
            evento.setNome(atualizarEventoRequest.nome());
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            evento.setDataInicio(atualizarEventoRequest.dataInicio());
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            evento.setDataFim(atualizarEventoRequest.dataInicio(), atualizarEventoRequest.dataFim());
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            evento.setEndereco(atualizarEventoRequest.endereco());
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            evento.setMensagemConvite(atualizarEventoRequest.mensagemConvite());
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        if (!mensagemErro.isEmpty())
            throw new BadArgumentException(mensagemErro);

        return eventoGateway.saveEvento(EventoMapper.toDto(evento));
    }
}
