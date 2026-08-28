package com.example.convidaja.infrastructure.persistence.jpa.models;

import com.example.convidaja.infrastructure.exceptions.BadJpaArgumentException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Profile;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "eventos")
@Getter
@NoArgsConstructor
@Profile("jpa")
public class EventoJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 45)
    private String nome;

    @Column(nullable = false)
    private LocalDateTime data;

    @Column(nullable = false, length = 255)
    private String endereco;

    public EventoJpa(Long id, String nome, LocalDateTime data, String endereco) {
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
            throw new BadJpaArgumentException(mensagemErro);

        this.id = id;
        this.nome = nome;
        this.data = data;
        this.endereco = endereco;
    }

    private void validarNome(String nome) {
        if (Objects.isNull(nome))
            throw new BadJpaArgumentException("O evento deve possuir um nome para ser armazenado no banco de dados.");

        if (nome.length() > 45)
            throw new BadJpaArgumentException("O nome do evento deve possuir até 45 caracteres para ser armazenado no banco de dados.");
    }

    private void validarData(LocalDateTime data) {
        if (Objects.isNull(data))
            throw new BadJpaArgumentException("O evento deve possuir uma data para ser armazenado no banco de dados.");
    }

    private void validarEndereco(String endereco) {
        if (Objects.isNull(endereco))
            throw new BadJpaArgumentException("O evento deve possuir um endereco para ser armazenado no banco de dados.");

        if (endereco.length() > 255)
            throw new BadJpaArgumentException("O endereço do evento deve possuir até 255 caracteres para ser armazenado no banco de dados.");
    }
}
