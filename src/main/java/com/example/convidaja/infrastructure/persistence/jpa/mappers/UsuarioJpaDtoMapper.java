package com.example.convidaja.infrastructure.persistence.jpa.mappers;

import com.example.convidaja.dtos.UsuarioDto;
import com.example.convidaja.dtos.responses.UsuarioResponse;
import com.example.convidaja.infrastructure.persistence.jpa.models.UsuarioJpa;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("jpa")
public class UsuarioJpaDtoMapper {

    public UsuarioJpa toJpa(UsuarioDto usuarioDto) {
        return new UsuarioJpa(usuarioDto.id(), usuarioDto.email(), usuarioDto.senha(), usuarioDto.tipo(), usuarioDto.tentativasLogin(), usuarioDto.dataUltimaTentativaFalhaLogin());
    }

    public UsuarioDto toDto(UsuarioJpa usuarioJpa) {
        return new UsuarioDto(usuarioJpa.getId(), usuarioJpa.getEmail(), usuarioJpa.getSenha(), usuarioJpa.getTipo(), usuarioJpa.getTentativasLogin(), usuarioJpa.getDataUltimaTentativaFalhaLogin());
    }

    public UsuarioResponse toResponse(UsuarioJpa usuarioJpa) {
        return new UsuarioResponse(usuarioJpa.getId(), usuarioJpa.getEmail(), usuarioJpa.getTipo());
    }
}
