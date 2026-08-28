package com.example.convidaja.usecases;

import com.example.convidaja.entidades.Usuario;
import com.example.convidaja.gateways.UsuarioGateway;

public class GetUsuarioByEmailUseCase {
    private final UsuarioGateway usuarioGateway;

    public GetUsuarioByEmailUseCase(UsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public Usuario executar(String email) {
        return usuarioGateway.getUsuarioByEmail(email);
    }
}
