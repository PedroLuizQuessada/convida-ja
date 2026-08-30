package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.ResponderConviteRequest;
import com.example.convidaja.entidades.Convidado;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.entidades.Notificacao;
import com.example.convidaja.gateways.ConvidadoGateway;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.mappers.ConvidadoMapper;
import com.example.convidaja.mappers.NotificacaoMapper;
import com.example.convidaja.utils.DataUtil;

public class ResponderConviteUseCase {
    private static final String ASSUNTO_NOTIFICACAO = "O convite para %s foi %s.";
    private static final String MENSAGEM_NOTIFICACAO = "Você %s o convite para o evento %s que acontecerá no dia %s das %s às %s. Favor não responder este e-mail.";
    private final ConvidadoGateway convidadoGateway;
    private final EventoGateway eventoGateway;
    private final NotificacaoGateway notificacaoGateway;

    public ResponderConviteUseCase(ConvidadoGateway convidadoGateway, EventoGateway eventoGateway, NotificacaoGateway notificacaoGateway) {
        this.convidadoGateway = convidadoGateway;
        this.eventoGateway = eventoGateway;
        this.notificacaoGateway = notificacaoGateway;
    }

    public void executar(ResponderConviteRequest responderConviteRequest) {
        Convidado convidado = convidadoGateway.getConvidadoByIdAndEmail(responderConviteRequest.convidadoId(), responderConviteRequest.convidadoEmail());
        Evento evento = eventoGateway.getEventoById(convidado.getEvento());

        if (responderConviteRequest.confirmado())
            convidado.aceitarConvite();
        else
            convidado.recusarConvite();

        convidadoGateway.saveConvidado(ConvidadoMapper.toDto(convidado));

        String assunto = String.format(ASSUNTO_NOTIFICACAO, evento.getNome(), responderConviteRequest.confirmado() ? "aceito" : "recusado");
        String mensagem = String.format(MENSAGEM_NOTIFICACAO,
                responderConviteRequest.confirmado() ? "aceitou" : "recusou",
                evento.getNome(),
                DataUtil.getDataFormatada(evento.getDataInicio()),
                DataUtil.getHorarioFormatado(evento.getDataInicio()),
                DataUtil.getHorarioFormatado(evento.getDataFim()));

        Notificacao notificacao = NotificacaoMapper.toEntidade(convidado.getEmail(), assunto, mensagem);
        notificacaoGateway.enviarNotificacao(NotificacaoMapper.toDto(notificacao));
    }
}
