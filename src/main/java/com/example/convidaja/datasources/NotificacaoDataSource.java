package com.example.convidaja.datasources;

import com.example.convidaja.dtos.NotificacaoDto;

public interface NotificacaoDataSource {
    void enviarNotificacao(NotificacaoDto notificacaoDto);
}
