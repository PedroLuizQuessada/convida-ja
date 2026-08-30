package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.NotificarConvidadoRequest;
import com.example.convidaja.entidades.Notificacao;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.mappers.NotificacaoMapper;
import com.example.convidaja.utils.DataUtil;

public class NotificarConvidadoUseCase {
    private static final String ASSUNTO_NOTIFICACAO = "Convite para %s.";
    private static final String MENSAGEM_NOTIFICACAO = """
        <p>%s</p>

        <table style="border-collapse: collapse; width: 100%%; max-width: 600px;">
            <tr>
                <td style="border: 1px solid #ddd; padding: 8px; font-weight: bold;">
                    Evento
                </td>
                <td style="border: 1px solid #ddd; padding: 8px;">
                    %s
                </td>
            </tr>
            <tr>
                <td style="border: 1px solid #ddd; padding: 8px; font-weight: bold;">
                    Data
                </td>
                <td style="border: 1px solid #ddd; padding: 8px;">
                    %s
                </td>
            </tr>
            <tr>
                <td style="border: 1px solid #ddd; padding: 8px; font-weight: bold;">
                    Horário
                </td>
                <td style="border: 1px solid #ddd; padding: 8px;">
                    %s às %s
                </td>
            </tr>
            <tr>
                <td style="border: 1px solid #ddd; padding: 8px; font-weight: bold;">
                    Endereço
                </td>
                <td style="border: 1px solid #ddd; padding: 8px;">
                    %s
                </td>
            </tr>
        </table>

        <p>
            Para responder ao convite, basta
            <a href="%s">acessar este link</a>.
        </p>

        <p>Favor não responder este e-mail.</p>
        """;
    private final String conviteUrl;
    private final NotificacaoGateway notificacaoGateway;

    public NotificarConvidadoUseCase(String conviteUrl, NotificacaoGateway notificacaoGateway) {
        this.conviteUrl = conviteUrl;
        this.notificacaoGateway = notificacaoGateway;
    }

    public void executar(NotificarConvidadoRequest notificarConvidadoRequest) {
        String conviteUrlFormatado = String.format(conviteUrl, notificarConvidadoRequest.convidadoId(), notificarConvidadoRequest.convidadoEmail());
        String assunto = String.format(ASSUNTO_NOTIFICACAO, notificarConvidadoRequest.eventoNome());
        String mensagem = String.format(MENSAGEM_NOTIFICACAO,
                notificarConvidadoRequest.mensagem(),
                notificarConvidadoRequest.eventoNome(),
                DataUtil.getDataFormatada(notificarConvidadoRequest.eventoDataInicio()),
                DataUtil.getHorarioFormatado(notificarConvidadoRequest.eventoDataInicio()),
                DataUtil.getHorarioFormatado(notificarConvidadoRequest.eventoDataFim()),
                notificarConvidadoRequest.eventoEndereco(),
                conviteUrlFormatado);

        Notificacao notificacao = NotificacaoMapper.toEntidade(notificarConvidadoRequest.convidadoEmail(), assunto, mensagem);
        notificacaoGateway.enviarNotificacao(NotificacaoMapper.toDto(notificacao));
    }

}
