package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.AdicionarConvidadoRequest;
import com.example.convidaja.entidades.Convidado;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.entidades.Notificacao;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.gateways.ConvidadoGateway;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.mappers.ConvidadoMapper;
import com.example.convidaja.mappers.NotificacaoMapper;

public class AdicionarConvidadoUseCase {
    private static final String ASSUNTO_NOTIFICACAO = "Convite para %s.";
    private static final String MENSAGEM_NOTIFICACAO = "Você foi convidado para %s que acontecerá em %s. O evento acontecerá em %s. Para responder ao convite, basta acessar %s. Favor não responder este e-mail.";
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
            String conviteUrlFormatado = String.format(conviteUrl, convidadoSalvo.getId(), convidadoSalvo.getEmail());
            String assunto = String.format(ASSUNTO_NOTIFICACAO, evento.getNome());
            String data = evento.getData().getDayOfMonth() + "/" + evento.getData().getMonthValue() + "/" + evento.getData().getYear();
            String mensagem = String.format(MENSAGEM_NOTIFICACAO, evento.getNome(), data, evento.getEndereco(), conviteUrlFormatado);

            Notificacao notificacao = NotificacaoMapper.toEntidade(convidadoSalvo.getEmail(), assunto, mensagem);
            notificacaoGateway.enviarNotificacao(NotificacaoMapper.toDto(notificacao));
        }

        return convidadoSalvo;
    }
}
