package com.example.convidaja.dtos.requests;

import com.example.convidaja.enums.TipoUsuarioEnum;

public record AtualizarUsuarioRequest(String email, TipoUsuarioEnum tipo) {
}
