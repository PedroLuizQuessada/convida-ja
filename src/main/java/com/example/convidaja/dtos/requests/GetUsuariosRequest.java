package com.example.convidaja.dtos.requests;

import com.example.convidaja.enums.CampoOrdenacaoUsuarioEnum;
import com.example.convidaja.enums.TipoUsuarioEnum;

public record GetUsuariosRequest(Integer page, Integer size, String email, TipoUsuarioEnum tipo, CampoOrdenacaoUsuarioEnum campoOrdenacao, Boolean ord) {

    public GetUsuariosRequest {
        page = page == null ? 0 : page;
        size = size == null ? 10 : size;
        campoOrdenacao = campoOrdenacao == null ? CampoOrdenacaoUsuarioEnum.ID : campoOrdenacao;
        ord = ord == null ? Boolean.TRUE : ord;
    }

}
