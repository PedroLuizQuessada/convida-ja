package com.example.convidaja.datasources;

import com.example.convidaja.dtos.UsuarioDto;
import com.example.convidaja.dtos.responses.UsuarioPageResponse;
import com.example.convidaja.enums.CampoOrdenacaoUsuarioEnum;
import com.example.convidaja.enums.TipoUsuarioEnum;

import java.util.Optional;

public interface UsuarioDataSource {
    Long countByEmail(String email);
    Optional<UsuarioDto> getUsuarioByEmail(String email);
    Optional<UsuarioDto> getUsuarioById(Long id);
    UsuarioDto saveUsuario(UsuarioDto usuarioDto);
    void deleteUsuarioById(Long id);
    UsuarioPageResponse getUsuarios(Integer page, Integer size, String email, TipoUsuarioEnum tipo, CampoOrdenacaoUsuarioEnum campoOrdenacao, Boolean ord);
    void resetarTentativasLogin(String email);
    void incrementarTentativasLogin(String email);
}
