package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.NotificarConvidadoRequest;
import com.example.convidaja.entidades.Notificacao;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.mappers.NotificacaoMapper;
import com.example.convidaja.utils.DataUtil;

public class NotificarConvidadoUseCase {
    private static final String ASSUNTO_NOTIFICACAO = "Convite para %s.";
    private static final String MENSAGEM_NOTIFICACAO = "Você foi convidado para %s que acontecerá das %s até às %s. O evento acontecerá em %s. Para responder ao convite, basta acessar %s. Favor não responder este e-mail.";
    private final String conviteUrl;
    private final NotificacaoGateway notificacaoGateway;

    public NotificarConvidadoUseCase(String conviteUrl, NotificacaoGateway notificacaoGateway) {
        this.conviteUrl = conviteUrl;
        this.notificacaoGateway = notificacaoGateway;
    }

    public void executar(NotificarConvidadoRequest notificarConvidadoRequest) {
        String conviteUrlFormatado = String.format(conviteUrl, notificarConvidadoRequest.convidadoId(), notificarConvidadoRequest.convidadoEmail());
        String assunto = String.format(ASSUNTO_NOTIFICACAO, notificarConvidadoRequest.eventoNome());
        String mensagem = String.format(MENSAGEM_NOTIFICACAO, notificarConvidadoRequest.eventoNome(),
                DataUtil.getDataFormatada(notificarConvidadoRequest.eventoDataInicio()),
                DataUtil.getDataFormatada(notificarConvidadoRequest.eventoDataFim()),
                notificarConvidadoRequest.eventoEndereco(), conviteUrlFormatado);

        Notificacao notificacao = NotificacaoMapper.toEntidade(notificarConvidadoRequest.convidadoEmail(), assunto, mensagem);
        notificacaoGateway.enviarNotificacao(NotificacaoMapper.toDto(notificacao));
    }

}
