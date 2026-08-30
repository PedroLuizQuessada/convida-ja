package com.example.convidaja.dtos.responses;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record EventoResponse(Long id, String nome, LocalDateTime dataInicio, LocalDateTime dataFim, String endereco, String mensagemConvite) {
    public String dataInicioFormatada() {
        return dataInicio.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public String dataFimFormatada() {
        return dataFim.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}
