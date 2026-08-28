package com.example.convidaja.dtos;

import com.example.convidaja.enums.TipoUsuarioEnum;

import java.time.LocalDateTime;

public record UsuarioDto(Long id, String email, String senha, TipoUsuarioEnum tipo, Long tentativasLogin, LocalDateTime dataUltimaTentativaFalhaLogin) {
}
