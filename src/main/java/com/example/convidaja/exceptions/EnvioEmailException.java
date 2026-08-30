package com.example.convidaja.exceptions;

public class EnvioEmailException extends RuntimeException {
    public EnvioEmailException() {
        super("Falha ao enviar e-mail");
    }
}
