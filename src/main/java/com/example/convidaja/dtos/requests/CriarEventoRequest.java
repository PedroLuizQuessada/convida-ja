package com.example.convidaja.dtos.requests;

import java.time.LocalDateTime;

public record CriarEventoRequest(String nome, LocalDateTime data, String endereco) {
}
