package com.example.convidaja.enums;

import lombok.Getter;

public enum CampoOrdenacaoEventoEnum {
    ID("id"),
    NOME("nome"),
    DATAINICIO("dataInicio"),
    DATAFIM("dataFim"),
    ENDERECO("endereco");

    @Getter
    private final String nome;

    CampoOrdenacaoEventoEnum(String nome) {
        this.nome = nome;
    }

    public static CampoOrdenacaoEventoEnum get(String texto) {
        for (CampoOrdenacaoEventoEnum campoOrdenacao : CampoOrdenacaoEventoEnum.values()) {
            if (campoOrdenacao.name().equalsIgnoreCase(texto))
                return campoOrdenacao;
        }
        return null;
    }
}
