package com.example.convidaja.usecases;

import com.example.convidaja.gateways.UsuarioGateway;

public class IncrementarTentativasLoginUseCase {

    private final UsuarioGateway usuarioGateway;

    public IncrementarTentativasLoginUseCase(UsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public void executar(String email) {
        usuarioGateway.incrementarTentativasLogin(email);
    }
}
