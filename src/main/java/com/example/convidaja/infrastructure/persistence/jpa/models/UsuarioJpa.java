package com.example.convidaja.infrastructure.persistence.jpa.models;

import com.example.convidaja.enums.TipoUsuarioEnum;
import com.example.convidaja.infrastructure.exceptions.BadJpaArgumentException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Profile;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "usuarios")
@Getter
@NoArgsConstructor
@Profile("jpa")
public class UsuarioJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 45)
    private String email;

    @Column(nullable = false, length = 255)
    private String senha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoUsuarioEnum tipo;

    @Column(name = "tentativas_login")
    private Long tentativasLogin;

    @Column(name = "data_ultima_tentativa_falha_login")
    private LocalDateTime dataUltimaTentativaFalhaLogin;

    public UsuarioJpa(Long id, String email, String senha, TipoUsuarioEnum tipo, Long tentativasLogin, LocalDateTime dataUltimaTentativaFalhaLogin) {
        String message = "";

        try {
            validarEmail(email);
        }
        catch (RuntimeException e) {
            message = message + " " + e.getMessage();
        }

        try {
            validarSenha(senha);
        }
        catch (RuntimeException e) {
            message = message + " " + e.getMessage();
        }

        try {
            validarTipo(tipo);
        }
        catch (RuntimeException e) {
            message = message + " " + e.getMessage();
        }

        if (!message.isEmpty())
            throw new BadJpaArgumentException(message);

        this.id = id;
        this.email = email;
        this.senha = senha;
        this.tipo = tipo;
        this.tentativasLogin = tentativasLogin;
        this.dataUltimaTentativaFalhaLogin = dataUltimaTentativaFalhaLogin;
    }

    private void validarEmail(String email) {
        if (Objects.isNull(email))
            throw new BadJpaArgumentException("O usuário deve possuir um e-mail para ser armazenado no banco de dados.");

        if (email.length() > 45)
            throw new BadJpaArgumentException("O e-mail do usuário deve possuir até 45 caracteres para ser armazenado no banco de dados.");
    }

    private void validarSenha(String senha) {
        if (Objects.isNull(senha))
            throw new BadJpaArgumentException("O usuário deve possuir uma senha para ser armazenado no banco de dados.");

        if (senha.length() > 255)
            throw new BadJpaArgumentException("Falha ao gerar senha criptografada do usuário, favor contactar o administrador.");
    }

    private void validarTipo(TipoUsuarioEnum tipo) {
        if (Objects.isNull(tipo))
            throw new BadJpaArgumentException("O usuário deve possuir tipo para ser armazenado no banco de dados.");
    }
}
