package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.RemoverConvidadoRequest;
import com.example.convidaja.entidades.Convidado;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.entidades.Notificacao;
import com.example.convidaja.gateways.ConvidadoGateway;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.mappers.NotificacaoMapper;
import com.example.convidaja.utils.DataUtil;

public class RemoverConvidadoUseCase {
    private static final String ASSUNTO_NOTIFICACAO = "O convite para %s foi revogado.";
    private static final String MENSAGEM_NOTIFICACAO = """
        <p>Seu convite para %s foi revogado. Seguem detalhes do evento.</p>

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

        <p>Favor não responder este e-mail.</p>
        """;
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
            String mensagem = String.format(MENSAGEM_NOTIFICACAO,
                    evento.getNome(),
                    evento.getNome(),
                    DataUtil.getDataFormatada(evento.getDataInicio()),
                    DataUtil.getHorarioFormatado(evento.getDataInicio()),
                    DataUtil.getHorarioFormatado(evento.getDataFim()),
                    evento.getEndereco());

            Notificacao notificacao = NotificacaoMapper.toEntidade(convidado.getEmail(), assunto, mensagem);
            notificacaoGateway.enviarNotificacao(NotificacaoMapper.toDto(notificacao));
        }
    }
}
