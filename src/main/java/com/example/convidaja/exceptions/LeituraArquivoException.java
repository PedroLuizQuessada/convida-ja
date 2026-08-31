package com.example.convidaja.exceptions;

public class LeituraArquivoException extends RuntimeException {
    public LeituraArquivoException() {
        super("Falha ao ler arquivo de convidados.");
    }
}
