package com.example.convidaja.gateways;

import com.example.convidaja.datasources.UsuarioDataSource;
import com.example.convidaja.dtos.UsuarioDto;
import com.example.convidaja.dtos.responses.UsuarioPageResponse;
import com.example.convidaja.entidades.Usuario;
import com.example.convidaja.enums.CampoOrdenacaoUsuarioEnum;
import com.example.convidaja.enums.TipoUsuarioEnum;
import com.example.convidaja.exceptions.NaoEncontradoException;
import com.example.convidaja.mappers.UsuarioMapper;

import java.util.Optional;

public class UsuarioGateway {
    private final UsuarioDataSource usuarioDataSource;

    public UsuarioGateway(UsuarioDataSource usuarioDataSource) {
        this.usuarioDataSource = usuarioDataSource;
    }

    public Long countByEmail(String email) {
        return usuarioDataSource.countByEmail(email);
    }

    public Usuario getUsuarioByEmail(String email) {
        Optional<UsuarioDto> optionalUsuarioDto = usuarioDataSource.getUsuarioByEmail(email);
        if (optionalUsuarioDto.isEmpty())
            throw new NaoEncontradoException(String.format("Usuário %s não encontrado.", email));
        return UsuarioMapper.toEntidade(optionalUsuarioDto.get());
    }

    public Usuario getUsuarioById(Long id) {
        Optional<UsuarioDto> optionalUsuarioDto = usuarioDataSource.getUsuarioById(id);
        if (optionalUsuarioDto.isEmpty())
            throw new NaoEncontradoException(String.format("Usuário %d não encontrado.", id));
        return UsuarioMapper.toEntidade(optionalUsuarioDto.get());
    }

    public Usuario saveUsuario(UsuarioDto usuarioDto) {
        UsuarioDto usuarioDtoSalvo = usuarioDataSource.saveUsuario(usuarioDto);
        return UsuarioMapper.toEntidade(usuarioDtoSalvo);
    }

    public void deleteUsuarioById(Long id) {
        usuarioDataSource.deleteUsuarioById(id);
    }

    public UsuarioPageResponse getUsuarios(Integer page, Integer size, String email, TipoUsuarioEnum tipo, CampoOrdenacaoUsuarioEnum campoOrdenacao, Boolean ord) {
        return usuarioDataSource.getUsuarios(page, size, email, tipo, campoOrdenacao, ord);
    }

    public void resetarTentativasLogin(String email) {
        usuarioDataSource.resetarTentativasLogin(email);
    }

    public void incrementarTentativasLogin(String email) {
        usuarioDataSource.incrementarTentativasLogin(email);
    }
}
