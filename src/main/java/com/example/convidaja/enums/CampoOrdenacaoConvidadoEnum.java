package com.example.convidaja.enums;

import lombok.Getter;

public enum CampoOrdenacaoConvidadoEnum {
    ID("id"),
    NOME("nome"),
    EMAIL("email"),
    CONFIRMADO("confirmado"),
    DATARESPOSTA("dataResposta");

    @Getter
    private final String nome;

    CampoOrdenacaoConvidadoEnum(String nome) {
        this.nome = nome;
    }

    public static CampoOrdenacaoConvidadoEnum get(String texto) {
        for (CampoOrdenacaoConvidadoEnum campoOrdenacao : CampoOrdenacaoConvidadoEnum.values()) {
            if (campoOrdenacao.name().equalsIgnoreCase(texto))
                return campoOrdenacao;
        }
        return null;
    }
}
