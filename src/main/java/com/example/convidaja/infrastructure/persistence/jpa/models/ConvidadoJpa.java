package com.example.convidaja.infrastructure.persistence.jpa.models;

import com.example.convidaja.infrastructure.exceptions.BadJpaArgumentException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Profile;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "convidados")
@Getter
@NoArgsConstructor
@Profile("jpa")
public class ConvidadoJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long evento;

    @Column(nullable = false, length = 45)
    private String nome;

    @Column(nullable = false, length = 45)
    private String email;

    @Column
    private Boolean confirmado;

    @Column
    private LocalDateTime dataResposta;

    public ConvidadoJpa(Long id, Long evento, String nome, String email, Boolean confirmado, LocalDateTime dataResposta) {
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

        if (!mensagemErro.isEmpty())
            throw new BadJpaArgumentException(mensagemErro);

        this.id = id;
        this.evento = evento;
        this.nome = nome;
        this.email = email;
        this.confirmado = confirmado;
        this.dataResposta = dataResposta;
    }

    private void validarEvento(Long evento) {
        if (Objects.isNull(evento))
            throw new BadJpaArgumentException("O convidado deve possuir um evento para ser armazenado no banco de dados.");
    }

    private void validarNome(String nome) {
        if (Objects.isNull(nome))
            throw new BadJpaArgumentException("O convidado deve possuir um nome para ser armazenado no banco de dados.");

        if (nome.length() > 45)
            throw new BadJpaArgumentException("O nome do convidado deve possuir até 45 caracteres para ser armazenado no banco de dados.");
    }

    private void validarEmail(String email) {
        if (Objects.isNull(email))
            throw new BadJpaArgumentException("O convidado deve possuir um e-mail para ser armazenado no banco de dados.");

        if (email.length() > 45)
            throw new BadJpaArgumentException("O e-mail do convidado deve possuir até 45 caracteres para ser armazenado no banco de dados.");
    }
}
