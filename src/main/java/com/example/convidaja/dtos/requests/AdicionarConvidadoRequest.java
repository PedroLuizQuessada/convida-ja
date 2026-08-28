package com.example.convidaja.dtos.requests;

public record AdicionarConvidadoRequest(Long evento, String nome, String email, Boolean confirmado, Boolean notificar) {
    public AdicionarConvidadoRequest {
        confirmado = confirmado != null && confirmado;
        notificar = notificar != null && notificar;
    }
}
