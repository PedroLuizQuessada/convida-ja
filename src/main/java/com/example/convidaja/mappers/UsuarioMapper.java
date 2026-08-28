package com.example.convidaja.mappers;

import com.example.convidaja.dtos.UsuarioDto;
import com.example.convidaja.dtos.requests.CriarUsuarioRequest;
import com.example.convidaja.dtos.responses.UsuarioResponse;
import com.example.convidaja.entidades.Usuario;

public class UsuarioMapper {
    private UsuarioMapper() {}

    public static Usuario toEntidade(CriarUsuarioRequest criarUsuarioRequest) {
        return new Usuario(null, criarUsuarioRequest.email(), criarUsuarioRequest.senha(),
                criarUsuarioRequest.tipo(), 0L, null, true);
    }

    public static Usuario toEntidade(UsuarioDto usuarioDto) {
        return new Usuario(usuarioDto.id(), usuarioDto.email(), usuarioDto.senha(), usuarioDto.tipo(), usuarioDto.tentativasLogin(), usuarioDto.dataUltimaTentativaFalhaLogin(), false);
    }

    public static UsuarioDto toDto(Usuario usuario) {
        return new UsuarioDto(usuario.getId(), usuario.getEmail(), usuario.getSenha(), usuario.getTipo(), usuario.getTentativasLogin(), usuario.getDataUltimaTentativaFalha());
    }

    public static UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getEmail(), usuario.getTipo());
    }
}
