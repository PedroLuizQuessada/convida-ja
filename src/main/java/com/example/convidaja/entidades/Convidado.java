package com.example.convidaja.entidades;

import com.example.convidaja.exceptions.BadArgumentException;
import lombok.Getter;
import org.apache.commons.validator.routines.EmailValidator;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
public class Convidado {

    private final Long id;
    private final Long evento;
    private String nome;
    private String email;
    private Boolean confirmado;
    private LocalDateTime dataResposta;

    public Convidado(Long id, Long evento, String nome, String email, Boolean confirmado, LocalDateTime dataResposta) {
        String mensagemErro = "";

        try {
            validarEvento(evento);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarNome(nome);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarEmail(email);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarDataResposta(dataResposta);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        if (!mensagemErro.isEmpty())
            throw new BadArgumentException(mensagemErro);

        this.id = id;
        this.evento = evento;
        this.nome = nome;
        this.email = email;
        this.confirmado = confirmado;
        this.dataResposta = dataResposta;
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome;
    }

    public void setEmail(String email) {
        validarEmail(email);
        this.email = email;
    }

    public void aceitarConvite() {
        confirmado = true;
        dataResposta = LocalDateTime.now();
    }

    public void recusarConvite() {
        confirmado = false;
        dataResposta = LocalDateTime.now();
    }

    private void validarEvento(Long evento) {
        if (Objects.isNull(evento)) {
            throw new BadArgumentException("O convidado deve possuir um evento.");
        }
    }

    private void validarNome(String nome) {
        if (Objects.isNull(nome) || nome.isEmpty()) {
            throw new BadArgumentException("O convidado deve possuir um nome.");
        }
    }

    private void validarEmail(String email) {
        if (Objects.isNull(email) || email.isEmpty())
            throw new BadArgumentException("O convidado deve possuir um e-mail.");

        if (!EmailValidator.getInstance().isValid(email))
            throw new BadArgumentException("E-mail inválido.");
    }

    private void validarDataResposta(LocalDateTime dataResposta) {
        if (!Objects.isNull(dataResposta) && dataResposta.isAfter(LocalDateTime.now()))
            throw new BadArgumentException("Data de resposta invalida.");
    }
}
