package com.example.convidaja.mappers;

import com.example.convidaja.dtos.NotificacaoDto;
import com.example.convidaja.entidades.Notificacao;

public class NotificacaoMapper {
    private NotificacaoMapper() {}

    public static Notificacao toEntidade(String destinatario, String assunto, String mensagem) {
        return new Notificacao(destinatario, assunto, mensagem);
    }

    public static NotificacaoDto toDto(Notificacao notificacao) {
        return new NotificacaoDto(notificacao.getDestinatario(), notificacao.getAssunto(), notificacao.getMensagem());
    }
}
