package com.example.convidaja.dtos.requests;

public record ResponderConviteRequest(Long convidadoId, String convidadoEmail, Boolean confirmado) {
}
