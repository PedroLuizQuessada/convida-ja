package com.example.convidaja.enums;

import lombok.Getter;

public enum CampoOrdenacaoUsuarioEnum {
    ID("id"),
    EMAIL("email"),
    TIPO("tipo");

    @Getter
    private final String nome;

    CampoOrdenacaoUsuarioEnum(String nome) {
        this.nome = nome;
    }

    public static CampoOrdenacaoUsuarioEnum get(String texto) {
        for (CampoOrdenacaoUsuarioEnum campoOrdenacao : CampoOrdenacaoUsuarioEnum.values()) {
            if (campoOrdenacao.name().equalsIgnoreCase(texto))
                return campoOrdenacao;
        }
        return null;
    }
}
