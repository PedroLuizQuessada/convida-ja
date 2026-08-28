package com.example.convidaja.dtos.responses;

import java.time.LocalDateTime;

public record SolicitacaoResponse(Long id, LocalDateTime validade, Boolean consumida, String email) {
}
