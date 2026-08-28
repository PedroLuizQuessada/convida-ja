package com.example.convidaja.exceptions;

public class UsuarioBloqueadoException extends RuntimeException {
    public UsuarioBloqueadoException() {
        super("Usuário bloqueado.");
    }
}
