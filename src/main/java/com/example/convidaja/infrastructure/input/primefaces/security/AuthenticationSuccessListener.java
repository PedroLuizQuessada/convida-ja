package com.example.convidaja.infrastructure.input.primefaces.security;

import com.example.convidaja.controllers.UsuarioController;
import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.datasources.UsuarioDataSource;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

@Component
@Profile("primefaces")
public class AuthenticationSuccessListener {

    private final UsuarioController usuarioController;

    public AuthenticationSuccessListener(UsuarioDataSource usuarioDataSource, NotificacaoDataSource notificacaoDataSource) {
        this.usuarioController = new UsuarioController(usuarioDataSource, notificacaoDataSource);
    }

    @EventListener
    public void onSuccess(AuthenticationSuccessEvent event) {
        String email = event.getAuthentication().getName();
        usuarioController.resetarTentativasLogin(email);
    }
}
