package com.example.convidaja.infrastructure.input.primefaces.services;

import com.example.convidaja.controllers.UsuarioController;
import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.datasources.UsuarioDataSource;
import com.example.convidaja.dtos.UsuarioDto;
import com.example.convidaja.enums.TipoUsuarioEnum;
import com.example.convidaja.exceptions.NaoEncontradoException;
import com.example.convidaja.exceptions.UsuarioBloqueadoException;
import org.springframework.context.annotation.Profile;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("primefaces")
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioController usuarioController;

    public UserDetailsServiceImpl(UsuarioDataSource usuarioDataSource, NotificacaoDataSource notificacaoDataSource) {
        this.usuarioController = new UsuarioController(usuarioDataSource, notificacaoDataSource);
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        UsuarioDto usuarioDto;
        try {
            usuarioDto = usuarioController.getCredenciaisUsuario(email);
            usuarioController.conferirBloqueioUsuarioUseCase(usuarioDto.tentativasLogin(), usuarioDto.dataUltimaTentativaFalhaLogin());
        }
        catch (NaoEncontradoException ex) {
            throw new UsernameNotFoundException("Usuário ou senha inválidos.");
        }
        catch (UsuarioBloqueadoException ex) {
            throw new UsernameNotFoundException("Usuário bloqueado.");
        }

        String nome = usuarioDto.email();
        String senha = usuarioDto.senha();
        TipoUsuarioEnum tipoUsuario = usuarioDto.tipo();

        return new org.springframework.security.core.userdetails.User(nome, senha, List.of(new SimpleGrantedAuthority(String.valueOf(tipoUsuario))));
    }
}
