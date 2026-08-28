package com.example.convidaja.exceptions;

public class GeracaoArquivoException extends RuntimeException {
    public GeracaoArquivoException() {
        super("Falha ao gerar arquivo de convidados em evento.");
    }
}
