package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.AdicionarConvidadoRequest;
import com.example.convidaja.dtos.requests.NotificarConvidadoRequest;
import com.example.convidaja.entidades.Convidado;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.gateways.ConvidadoGateway;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.mappers.ConvidadoMapper;

public class AdicionarConvidadoUseCase {
    private final String conviteUrl;
    private final ConvidadoGateway convidadoGateway;
    private final EventoGateway eventoGateway;
    private final NotificacaoGateway notificacaoGateway;

    public AdicionarConvidadoUseCase(String conviteUrl, ConvidadoGateway convidadoGateway, EventoGateway eventoGateway, NotificacaoGateway notificacaoGateway) {
        this.conviteUrl = conviteUrl;
        this.convidadoGateway = convidadoGateway;
        this.eventoGateway = eventoGateway;
        this.notificacaoGateway = notificacaoGateway;
    }

    public Convidado executar(AdicionarConvidadoRequest adicionarConvidadoRequest) {
        Convidado convidado = ConvidadoMapper.toEntidade(adicionarConvidadoRequest);
        Evento evento = eventoGateway.getEventoById(convidado.getEvento());

        if (convidadoGateway.countByEventoIdAndEmail(adicionarConvidadoRequest.evento(), adicionarConvidadoRequest.email()) > 0) {
            throw new BadArgumentException("E-mail já está convidado para este evento.");
        }

        Convidado convidadoSalvo = convidadoGateway.saveConvidado(ConvidadoMapper.toDto(convidado));

        if (adicionarConvidadoRequest.notificar()) {
            NotificarConvidadoUseCase notificarConvidadoUseCase = new NotificarConvidadoUseCase(conviteUrl, notificacaoGateway);
            notificarConvidadoUseCase.executar(
                    new NotificarConvidadoRequest(
                            convidadoSalvo.getId(),
                            convidadoSalvo.getEmail(),
                            evento.getMensagemConvite(),
                            evento.getNome(),
                            evento.getDataInicio(),
                            evento.getDataFim(),
                            evento.getEndereco()));
        }

        return convidadoSalvo;
    }
}
