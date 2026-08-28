package com.example.convidaja.dtos;

import java.time.LocalDateTime;

public record SolicitacaoDto(Long id, String email, String codigo, LocalDateTime validade, Boolean consumida) {
}
