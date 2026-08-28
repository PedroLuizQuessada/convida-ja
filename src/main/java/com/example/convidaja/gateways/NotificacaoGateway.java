package com.example.convidaja.gateways;

import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.dtos.NotificacaoDto;

public class NotificacaoGateway {
    private final NotificacaoDataSource notificacaoDataSource;

    public NotificacaoGateway(NotificacaoDataSource notificacaoDataSource) {
        this.notificacaoDataSource = notificacaoDataSource;
    }

    public void enviarNotificacao(NotificacaoDto notificacaoDto) {
        notificacaoDataSource.enviarNotificacao(notificacaoDto);
    }
}
