package com.example.convidaja.dtos.responses;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record ConvidadoResponse(Long id, Long evento, String nome, String email, Boolean confirmado, LocalDateTime dataResposta) {
    public String dataRespostaFormatada() {
        return dataResposta == null ? null : dataResposta.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }
}
