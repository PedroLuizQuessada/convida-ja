package com.example.convidaja.usecases;

import com.example.convidaja.gateways.UsuarioGateway;

public class ResetarTentativasLoginUseCase {

    private final UsuarioGateway usuarioGateway;

    public ResetarTentativasLoginUseCase(UsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public void executar(String email) {
        usuarioGateway.resetarTentativasLogin(email);
    }
}
