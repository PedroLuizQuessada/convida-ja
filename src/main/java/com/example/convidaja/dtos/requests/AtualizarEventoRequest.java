package com.example.convidaja.dtos.requests;

import java.time.LocalDateTime;

public record AtualizarEventoRequest(String nome, LocalDateTime dataInicio, LocalDateTime dataFim, String endereco, String mensagemConvite) {
}
