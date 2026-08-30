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

    @Column(nullable = false, name = "data_inicio")
    private LocalDateTime dataInicio;

    @Column(nullable = false, name = "data_fim")
    private LocalDateTime dataFim;

    @Column(nullable = false, length = 255)
    private String endereco;

    @Column(nullable = false, length = 255)
    private String mensagemConvite;

    public EventoJpa(Long id, String nome, LocalDateTime dataInicio, LocalDateTime dataFim, String endereco, String mensagemConvite) {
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
            validarDataFim(dataFim);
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

        try {
            validarMensagemConvite(mensagemConvite);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        if (!mensagemErro.isEmpty())
            throw new BadJpaArgumentException(mensagemErro);

        this.id = id;
        this.nome = nome;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.endereco = endereco;
        this.mensagemConvite = mensagemConvite;
    }

    private void validarNome(String nome) {
        if (Objects.isNull(nome))
            throw new BadJpaArgumentException("O evento deve possuir um nome para ser armazenado no banco de dados.");

        if (nome.length() > 45)
            throw new BadJpaArgumentException("O nome do evento deve possuir até 45 caracteres para ser armazenado no banco de dados.");
    }

    private void validarDataInicio(LocalDateTime dataInicio) {
        if (Objects.isNull(dataInicio))
            throw new BadJpaArgumentException("O evento deve possuir uma data de início para ser armazenado no banco de dados.");
    }

    private void validarDataFim(LocalDateTime dataFim) {
        if (Objects.isNull(dataFim))
            throw new BadJpaArgumentException("O evento deve possuir uma data de fim para ser armazenado no banco de dados.");
    }

    private void validarEndereco(String endereco) {
        if (Objects.isNull(endereco))
            throw new BadJpaArgumentException("O evento deve possuir um endereco para ser armazenado no banco de dados.");

        if (endereco.length() > 255)
            throw new BadJpaArgumentException("O endereço do evento deve possuir até 255 caracteres para ser armazenado no banco de dados.");
    }

    private void validarMensagemConvite(String mensagemConvite) {
        if (Objects.isNull(mensagemConvite))
            throw new BadJpaArgumentException("O evento deve possuir uma mensagem de convite para ser armazenado no banco de dados.");

        if (mensagemConvite.length() > 255)
            throw new BadJpaArgumentException("A mensagem de convite do evento deve possuir até 255 caracteres para ser armazenada no banco de dados.");
    }
}
