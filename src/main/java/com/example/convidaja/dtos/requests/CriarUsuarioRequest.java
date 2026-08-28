package com.example.convidaja.dtos.requests;

import com.example.convidaja.enums.TipoUsuarioEnum;

public record CriarUsuarioRequest(String email, String senha, TipoUsuarioEnum tipo) {
}
