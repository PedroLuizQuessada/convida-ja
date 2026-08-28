package com.example.convidaja.dtos.responses;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record EventoResponse(Long id, String nome, LocalDateTime data, String endereco) {
    public String dataFormatada() {
        return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}
