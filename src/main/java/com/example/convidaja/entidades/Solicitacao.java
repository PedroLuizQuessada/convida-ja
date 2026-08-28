package com.example.convidaja.entidades;

import com.example.convidaja.exceptions.BadArgumentException;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.validator.routines.EmailValidator;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

@Getter
public class Solicitacao {
    private final Long id;
    private final String email;
    private final String codigo;
    private final LocalDateTime validade;
    @Setter
    private Boolean consumida;

    public Solicitacao(String email) {
        String mensagemErro = "";

        try {
            validarEmail(email);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        if (!mensagemErro.isEmpty())
            throw new BadArgumentException(mensagemErro);

        Random rand = new Random();
        this.id = null;
        this.email = email;
        this.codigo = 100000 + rand.nextInt(900000) + "";
        this.validade = LocalDateTime.now().plusMinutes(30);
        this.consumida = false;
    }

    public Solicitacao(Long id, String email, String codigo, LocalDateTime validade, Boolean consumida) {
        String mensagemErro = "";

        try {
            validarEmail(email);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarCodigo(codigo);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarValidade(validade);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        if (!mensagemErro.isEmpty())
            throw new BadArgumentException(mensagemErro);

        this.id = id;
        this.email = email;
        this.codigo = codigo;
        this.validade = validade;
        this.consumida = consumida;
    }

    private void validarEmail(String email) {
        if (Objects.isNull(email) || email.isEmpty())
            throw new BadArgumentException("A solicitação deve possuir um e-mail.");

        if (!EmailValidator.getInstance().isValid(email))
            throw new BadArgumentException("E-mail inválido.");
    }

    private void validarCodigo(String codigo) {
        if (Objects.isNull(codigo))
            throw new BadArgumentException("A solicitação deve possuir um código.");

        if (codigo.length() != 6)
            throw new BadArgumentException("Código inválido.");
    }

    private void validarValidade(LocalDateTime validade) {
        if (Objects.isNull(validade))
            throw new BadArgumentException(("A solicitação deve possuir uma data de validade."));
        if (validade.isBefore(LocalDateTime.now()))
            throw new BadArgumentException(("A validade da solicitação deve ser uma data futura."));
    }
}
