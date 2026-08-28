package com.example.convidaja.infrastructure.persistence.jpa.seed;

import com.example.convidaja.controllers.UsuarioController;
import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.datasources.UsuarioDataSource;
import com.example.convidaja.exceptions.BadArgumentException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Profile("jpa")
public class UsuarioSeed {

    @Value("${usuario-seed.email}")
    private String usuarioSeedEmail;

    @Value("${usuario-seed.senha}")
    private String usuarioSeedSenha;

    private final UsuarioController usuarioController;

    public UsuarioSeed(UsuarioDataSource usuarioDataSource, NotificacaoDataSource notificacaoDataSource) {
        this.usuarioController = new UsuarioController(usuarioDataSource, notificacaoDataSource);
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void loadData() {
        try {
            usuarioController.criarUsuarioAdmin(usuarioSeedEmail, usuarioSeedSenha);
        }
        catch (BadArgumentException ignored) {}
    }
}
