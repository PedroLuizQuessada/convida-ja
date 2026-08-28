package com.example.convidaja.usecases;

import com.example.convidaja.exceptions.UsuarioBloqueadoException;

import java.time.LocalDateTime;

public class ConferirBloqueioUsuarioUseCase {

    public void executar(Long tentativasLogin, LocalDateTime dataUltimaTentativaFalhaLogin) throws UsuarioBloqueadoException {
        if (tentativasLogin != null
                && tentativasLogin >= 3
                && dataUltimaTentativaFalhaLogin.plusMinutes(30).isAfter(LocalDateTime.now()))
            throw new UsuarioBloqueadoException();
    }

}
