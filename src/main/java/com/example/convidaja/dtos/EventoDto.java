package com.example.convidaja.dtos;

import java.time.LocalDateTime;

public record EventoDto(Long id, String nome, LocalDateTime dataInicio, LocalDateTime dataFim, String endereco, String mensagemConvite) {
}
