package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.GetUsuariosRequest;
import com.example.convidaja.dtos.responses.UsuarioPageResponse;
import com.example.convidaja.gateways.UsuarioGateway;

public class GetUsuariosUseCase {

    private final UsuarioGateway usuarioGateway;

    public GetUsuariosUseCase(UsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public UsuarioPageResponse executar(GetUsuariosRequest getUsuariosRequest) {
        return usuarioGateway.getUsuarios(getUsuariosRequest.page(), getUsuariosRequest.size(), getUsuariosRequest.email(), getUsuariosRequest.tipo(), getUsuariosRequest.campoOrdenacao(), getUsuariosRequest.ord());
    }
}
