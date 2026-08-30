package com.example.convidaja.entidades;

import com.example.convidaja.exceptions.BadArgumentException;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
public class Evento {

    private final Long id;
    private String nome;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private String endereco;

    public Evento(Long id, String nome, LocalDateTime dataInicio, LocalDateTime dataFim, String endereco) {
        String mensagemErro = "";

        try {
            validarNome(nome);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarDataInicio(dataInicio);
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
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.endereco = endereco;
    }

    public void setNome(String nome) {
        validarNome(nome);
        this.nome = nome;
    }

    public void setDataInicio(LocalDateTime dataInicio) {
        validarDataInicio(dataInicio);
        this.dataInicio = dataInicio;
    }

    public void setDataFim(LocalDateTime dataFim) {
        validarDataFim(dataFim);
        this.dataFim = dataFim;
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

    private void validarDataInicio(LocalDateTime dataInicio) {
        if (Objects.isNull(dataInicio)) {
            throw new BadArgumentException("O evento deve possuir uma data de início.");
        }
    }

    private void validarDataFim(LocalDateTime dataFim) {
        if (Objects.isNull(dataFim)) {
            throw new BadArgumentException("O evento deve possuir uma data de fim.");
        }
    }

    private void validarEndereco(String endereco) {
        if (Objects.isNull(endereco) || endereco.isEmpty()) {
            throw new BadArgumentException("O evento deve possuir um endereço.");
        }
    }
}
