package com.example.convidaja.enums;

import java.util.ArrayList;
import java.util.List;

public enum TipoUsuarioEnum {
    ADMIN,
    GERENTE,
    OPERADOR;

    public static TipoUsuarioEnum get(String texto) {
        for (TipoUsuarioEnum tipoUsuario : TipoUsuarioEnum.values()) {
            if (tipoUsuario.name().equalsIgnoreCase(texto))
                return tipoUsuario;
        }
        return null;
    }

    public static TipoUsuarioEnum[] getTiposUsuarioCriaveis() {
        List<TipoUsuarioEnum> tiposUsuarioCriaveis = new ArrayList<>();
        for (TipoUsuarioEnum tipoUsuario : TipoUsuarioEnum.values()) {
            if (!tipoUsuario.equals(TipoUsuarioEnum.ADMIN))
                tiposUsuarioCriaveis.add(tipoUsuario);
        }
        return tiposUsuarioCriaveis.toArray(new TipoUsuarioEnum[0]);
    }
}
