package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.RemoverConvidadoRequest;
import com.example.convidaja.entidades.Convidado;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.entidades.Notificacao;
import com.example.convidaja.gateways.ConvidadoGateway;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.mappers.NotificacaoMapper;

public class RemoverConvidadoUseCase {
    private static final String ASSUNTO_NOTIFICACAO = "O convite para %s foi revogado.";
    private static final String MENSAGEM_NOTIFICACAO = "Seu convite para %s que acontecerá em %s foi revogado. Favor não responder este e-mail.";
    private final ConvidadoGateway convidadoGateway;
    private final EventoGateway eventoGateway;
    private final NotificacaoGateway notificacaoGateway;

    public RemoverConvidadoUseCase(ConvidadoGateway convidadoGateway, EventoGateway eventoGateway, NotificacaoGateway notificacaoGateway) {
        this.convidadoGateway = convidadoGateway;
        this.eventoGateway = eventoGateway;
        this.notificacaoGateway = notificacaoGateway;
    }

    public void executar(RemoverConvidadoRequest removerConvidadoRequest) {
        Convidado convidado = convidadoGateway.getConvidadoById(removerConvidadoRequest.convidadoId());
        Evento evento = eventoGateway.getEventoById(convidado.getEvento());

        convidadoGateway.deleteConvidadoById(removerConvidadoRequest.convidadoId());

        if (removerConvidadoRequest.notificar()) {
            String assunto = String.format(ASSUNTO_NOTIFICACAO, evento.getNome());
            String data = evento.getData().getDayOfMonth() + "/" + evento.getData().getMonthValue() + "/" + evento.getData().getYear();
            String mensagem = String.format(MENSAGEM_NOTIFICACAO, evento.getNome(), data);

            Notificacao notificacao = NotificacaoMapper.toEntidade(convidado.getEmail(), assunto, mensagem);
            notificacaoGateway.enviarNotificacao(NotificacaoMapper.toDto(notificacao));
        }
    }
}
