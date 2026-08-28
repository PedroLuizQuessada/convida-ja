package com.example.convidaja.dtos.responses;

import com.example.convidaja.enums.TipoUsuarioEnum;

public record UsuarioResponse(Long id, String email, TipoUsuarioEnum tipo) {
}
