package com.example.convidaja.entidades;

import com.example.convidaja.enums.TipoUsuarioEnum;
import com.example.convidaja.exceptions.BadArgumentException;
import lombok.Getter;
import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
public class Usuario {

    private final Long id;
    private String email;
    private String senha;
    private TipoUsuarioEnum tipo;
    private final Long tentativasLogin;
    private final LocalDateTime dataUltimaTentativaFalha;

    public Usuario(Long id, String email, String senha, TipoUsuarioEnum tipo, Long tentativasLogin, LocalDateTime dataUltimaTentativaFalha, Boolean senhaDescriptografada) {
        String mensagemErro = "";

        try {
            validarEmail(email);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarSenha(senha, senhaDescriptografada);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarTipo(tipo);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        if (!mensagemErro.isEmpty())
            throw new BadArgumentException(mensagemErro);

        this.id = id;
        this.email = email;
        if (senhaDescriptografada) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            this.senha = encoder.encode(senha);
        }
        else {
            this.senha = senha;
        }
        this.tipo = tipo;
        this.tentativasLogin = tentativasLogin;
        this.dataUltimaTentativaFalha = dataUltimaTentativaFalha;
    }

    public void setSenha(String senha, Boolean senhaDescriptografada) {
        validarSenha(senha, senhaDescriptografada);

        if (senhaDescriptografada) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            this.senha = encoder.encode(senha);
        }
        else {
            this.senha = senha;
        }
    }

    public void setEmail(String email) {
        validarEmail(email);
        this.email = email;
    }

    public void setTipo(TipoUsuarioEnum tipo) {
        validarTipo(tipo);
        this.tipo = tipo;
    }

    public static void validarSenha(String senha) {
        if (Objects.isNull(senha) || senha.isEmpty())
            throw new BadArgumentException("O usuário deve possuir uma senha.");

        if (senha.length() < 6)
            throw new BadArgumentException("A senha do usuário deve possuir ao menos 6 caracteres.");
    }

    private void validarEmail(String email) {
        if (Objects.isNull(email) || email.isEmpty())
            throw new BadArgumentException("O usuário deve possuir um e-mail.");

        if (!EmailValidator.getInstance().isValid(email))
            throw new BadArgumentException("E-mail inválido.");
    }

    private void validarSenha(String senha, Boolean senhaDescriptografada) {
        if (Objects.isNull(senha) || senha.isEmpty())
            throw new BadArgumentException("O usuário deve possuir uma senha.");

        if (senhaDescriptografada && senha.length() < 6)
            throw new BadArgumentException("A senha do usuário deve possuir ao menos 6 caracteres.");
    }

    private void validarTipo(TipoUsuarioEnum tipo) {
        if (Objects.isNull(tipo)) {
            throw new BadArgumentException("O usuário deve possuir um tipo de usuário.");
        }
    }
}
