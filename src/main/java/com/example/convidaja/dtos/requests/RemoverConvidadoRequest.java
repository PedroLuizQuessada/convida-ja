package com.example.convidaja.dtos.requests;

public record RemoverConvidadoRequest(Long convidadoId, Boolean notificar) {
    public RemoverConvidadoRequest {
        notificar = notificar != null && notificar;
    }
}
