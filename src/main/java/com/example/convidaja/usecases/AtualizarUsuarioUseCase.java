package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.AtualizarUsuarioRequest;
import com.example.convidaja.entidades.Usuario;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.gateways.UsuarioGateway;
import com.example.convidaja.mappers.UsuarioMapper;

public class AtualizarUsuarioUseCase {
    private final UsuarioGateway usuarioGateway;

    public AtualizarUsuarioUseCase(UsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public Usuario executar(Long id, AtualizarUsuarioRequest atualizarUsuarioRequest) {
        Usuario usuario = usuarioGateway.getUsuarioById(id);

        String mensagemErro = "";
        try {
            usuario.setEmail(atualizarUsuarioRequest.email());
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            usuario.setTipo(atualizarUsuarioRequest.tipo());
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        if (!mensagemErro.isEmpty())
            throw new BadArgumentException(mensagemErro);

        if (usuarioGateway.countByEmail(atualizarUsuarioRequest.email()) > 0) {
            throw new BadArgumentException("E-mail já está sendo utilizado.");
        }

        return usuarioGateway.saveUsuario(UsuarioMapper.toDto(usuario));
    }
}
