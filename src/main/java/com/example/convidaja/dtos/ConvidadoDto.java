package com.example.convidaja.dtos;

import java.time.LocalDateTime;

public record ConvidadoDto(Long id, Long evento, String nome, String email, Boolean confirmado, LocalDateTime dataResposta) {
}
