package com.example.convidaja.controllers;

import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.datasources.UsuarioDataSource;
import com.example.convidaja.dtos.UsuarioDto;
import com.example.convidaja.dtos.requests.AtualizarUsuarioRequest;
import com.example.convidaja.dtos.requests.CriarUsuarioRequest;
import com.example.convidaja.dtos.requests.GetUsuariosRequest;
import com.example.convidaja.dtos.responses.UsuarioPageResponse;
import com.example.convidaja.dtos.responses.UsuarioResponse;
import com.example.convidaja.entidades.Usuario;
import com.example.convidaja.enums.TipoUsuarioEnum;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.gateways.UsuarioGateway;
import com.example.convidaja.mappers.UsuarioMapper;
import com.example.convidaja.usecases.*;

import java.time.LocalDateTime;

public class UsuarioController {
    private final UsuarioDataSource usuarioDataSource;
    private final NotificacaoDataSource notificacaoDataSource;

    public UsuarioController(UsuarioDataSource usuarioDataSource, NotificacaoDataSource notificacaoDataSource) {
        this.usuarioDataSource = usuarioDataSource;
        this.notificacaoDataSource = notificacaoDataSource;
    }

    public void apagarUsuario(Long id) {
        UsuarioGateway usuarioGateway = new UsuarioGateway(usuarioDataSource);
        NotificacaoGateway notificacaoGateway = new NotificacaoGateway(notificacaoDataSource);

        ApagarUsuarioUseCase useCase = new ApagarUsuarioUseCase(usuarioGateway, notificacaoGateway);
        useCase.executar(id);
    }

    public UsuarioDto getCredenciaisUsuario(String email) {
        UsuarioGateway usuarioGateway = new UsuarioGateway(usuarioDataSource);

        GetUsuarioByEmailUseCase useCase = new GetUsuarioByEmailUseCase(usuarioGateway);

        Usuario usuario = useCase.executar(email);

        return UsuarioMapper.toDto(usuario);
    }

    public UsuarioResponse criarUsuario(CriarUsuarioRequest criarUsuarioRequest) {
        UsuarioGateway usuarioGateway = new UsuarioGateway(usuarioDataSource);
        NotificacaoGateway notificacaoGateway = new NotificacaoGateway(notificacaoDataSource);

        CriarUsuarioUseCase useCase = new CriarUsuarioUseCase(usuarioGateway, notificacaoGateway);

        Usuario usuario = useCase.executar(criarUsuarioRequest, false);

        return UsuarioMapper.toResponse(usuario);
    }

    public UsuarioResponse criarUsuarioAdmin(String email, String senha) {
        UsuarioGateway usuarioGateway = new UsuarioGateway(usuarioDataSource);
        NotificacaoGateway notificacaoGateway = new NotificacaoGateway(notificacaoDataSource);

        CriarUsuarioUseCase useCase = new CriarUsuarioUseCase(usuarioGateway, notificacaoGateway);

        Usuario usuario = useCase.executar(new CriarUsuarioRequest(email, senha, TipoUsuarioEnum.ADMIN), true);

        return UsuarioMapper.toResponse(usuario);
    }

    public UsuarioResponse atualizarUsuario(Long id, AtualizarUsuarioRequest atualizarUsuarioRequest) {
        UsuarioGateway usuarioGateway = new UsuarioGateway(usuarioDataSource);
        AtualizarUsuarioUseCase useCase = new AtualizarUsuarioUseCase(usuarioGateway);

        Usuario usuario = useCase.executar(id, atualizarUsuarioRequest);

        return UsuarioMapper.toResponse(usuario);
    }

    public UsuarioPageResponse getUsuarios(GetUsuariosRequest getUsuariosRequest) {
        UsuarioGateway usuarioGateway = new UsuarioGateway(usuarioDataSource);
        GetUsuariosUseCase useCase = new GetUsuariosUseCase(usuarioGateway);

        return useCase.executar(getUsuariosRequest);
    }

    public void resetarTentativasLogin(String email) {
        UsuarioGateway usuarioGateway = new UsuarioGateway(usuarioDataSource);
        ResetarTentativasLoginUseCase useCase = new ResetarTentativasLoginUseCase(usuarioGateway);
        useCase.executar(email);
    }

    public void incrementarTentativasLogin(String email) {
        UsuarioGateway usuarioGateway = new UsuarioGateway(usuarioDataSource);
        IncrementarTentativasLoginUseCase useCase = new IncrementarTentativasLoginUseCase(usuarioGateway);
        useCase.executar(email);
    }

    public void conferirBloqueioUsuarioUseCase(Long tentativasLogin, LocalDateTime dataUltimaTentativaFalhaLogin) {
        ConferirBloqueioUsuarioUseCase useCase = new ConferirBloqueioUsuarioUseCase();
        useCase.executar(tentativasLogin, dataUltimaTentativaFalhaLogin);
    }
}
