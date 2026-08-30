package com.example.convidaja.dtos.requests;

import com.example.convidaja.enums.CampoOrdenacaoEventoEnum;

import java.time.LocalDate;

public record GetEventosRequest(Integer page, Integer size, String nome, LocalDate dataInicio, LocalDate dataFim, String endereco, CampoOrdenacaoEventoEnum campoOrdenacao, Boolean ord) {

    public GetEventosRequest {
        page = page == null ? 0 : page;
        size = size == null ? 10 : size;
        campoOrdenacao = campoOrdenacao == null ? CampoOrdenacaoEventoEnum.NOME : campoOrdenacao;
        ord = ord == null ? Boolean.TRUE : ord;
    }

}
