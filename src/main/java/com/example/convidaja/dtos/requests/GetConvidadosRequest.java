package com.example.convidaja.dtos.requests;

import com.example.convidaja.enums.CampoOrdenacaoConvidadoEnum;

import java.time.LocalDate;

public record GetConvidadosRequest(Integer page, Integer size, Long evento, String nome, String email, Boolean confirmado, LocalDate dataResposta, CampoOrdenacaoConvidadoEnum campoOrdenacao, Boolean ord) {

    public GetConvidadosRequest {
        page = page == null ? 0 : page;
        size = size == null ? 10 : size;
        campoOrdenacao = campoOrdenacao == null ? CampoOrdenacaoConvidadoEnum.NOME : campoOrdenacao;
        ord = ord == null ? Boolean.TRUE : ord;
    }

}
