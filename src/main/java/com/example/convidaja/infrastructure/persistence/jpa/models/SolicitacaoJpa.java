package com.example.convidaja.infrastructure.persistence.jpa.models;

import com.example.convidaja.infrastructure.exceptions.BadJpaArgumentException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Profile;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "solicitacoes")
@Getter
@NoArgsConstructor
@Profile("jpa")
public class SolicitacaoJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 45)
    private String email;

    @Column(nullable = false)
    private String codigo;

    @Column(nullable = false)
    private LocalDateTime validade;

    @Column(nullable = false)
    private Boolean consumida;

    public SolicitacaoJpa(Long id, String email, String codigo, LocalDateTime validade, Boolean consumida) {
        String message = "";

        try {
            validarEmail(email);
        }
        catch (RuntimeException e) {
            message = message + " " + e.getMessage();
        }

        try {
            validarCodigo(codigo);
        }
        catch (RuntimeException e) {
            message = message + " " + e.getMessage();
        }

        try {
            validarValidade(validade);
        }
        catch (RuntimeException e) {
            message = message + " " + e.getMessage();
        }

        try {
            validarConsumida(consumida);
        }
        catch (RuntimeException e) {
            message = message + " " + e.getMessage();
        }

        if (!message.isEmpty())
            throw new BadJpaArgumentException(message);

        this.id = id;
        this.email = email;
        this.codigo = codigo;
        this.validade = validade;
        this.consumida = consumida;
    }

    private void validarEmail(String email) {
        if (Objects.isNull(email))
            throw new BadJpaArgumentException("A solicitação deve possuir um e-mail para ser armazenado no banco de dados.");

        if (email.length() > 45)
            throw new BadJpaArgumentException("O e-mail da solicitação deve possuir até 45 caracteres para ser armazenado no banco de dados.");
    }

    private void validarCodigo(String codigo) {
        if (Objects.isNull(codigo))
            throw new BadJpaArgumentException("A solicitação deve possuir um código para ser armazenado no banco de dados.");
    }

    private void validarValidade(LocalDateTime validade) {
        if (Objects.isNull(validade))
            throw new BadJpaArgumentException("A solicitação deve possuir uma validade para ser armazenada no banco de dados.");
    }

    private void validarConsumida(Boolean consumida) {
        if (Objects.isNull(consumida))
            throw new BadJpaArgumentException("A solicitação deve possuir um indicativo de se foi consumida para ser armazenada no banco de dados.");
    }
}
