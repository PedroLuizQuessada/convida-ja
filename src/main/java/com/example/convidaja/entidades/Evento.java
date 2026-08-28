package com.example.convidaja.entidades;

import com.example.convidaja.exceptions.BadArgumentException;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
public class Evento {

    private final Long id;
    private String nome;
    private LocalDateTime data;
    private String endereco;

    public Evento(Long id, String nome, LocalDateTime data, String endereco) {
        String mensagemErro = "";

        try {
            validarNome(nome);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarData(data);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarEndereco(endereco);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        if (!mensagemErro.isEmpty())
            throw new BadArgumentException(mensagemErro);

        this.id = id;
        this.nome = nome;
        this.data = data;
        this.endereco = endereco;
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome;
    }

    public void setData(LocalDateTime data) {
        validarData(data);
        this.data = data;
    }

    public void setEndereco(String endereco) {
        validarEndereco(endereco);
        this.endereco = endereco;
    }

    private void validarNome(String nome) {
        if (Objects.isNull(nome) || nome.isEmpty()) {
            throw new BadArgumentException("O evento deve possuir um nome.");
        }
    }

    private void validarData(LocalDateTime data) {
        if (Objects.isNull(data)) {
            throw new BadArgumentException("O evento deve possuir uma data.");
        }
    }

    private void validarEndereco(String endereco) {
        if (Objects.isNull(endereco) || endereco.isEmpty()) {
            throw new BadArgumentException("O evento deve possuir um endereço.");
        }
    }
}
