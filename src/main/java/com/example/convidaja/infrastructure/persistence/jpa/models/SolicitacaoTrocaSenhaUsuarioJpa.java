package com.example.convidaja.infrastructure.persistence.jpa.models;

import com.example.convidaja.infrastructure.exceptions.BadJpaArgumentException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Profile;

import java.util.Objects;

@Entity
@Table(name = "solicitacoes_troca_senha_usuario")
@Getter
@NoArgsConstructor
@Profile("jpa")
public class SolicitacaoTrocaSenhaUsuarioJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "nova_senha", length = 255)
    private String novaSenha;

    @OneToOne(optional = false, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(unique = true, nullable = false, referencedColumnName = "id")
    private SolicitacaoJpa solicitacao;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, referencedColumnName = "id")
    private UsuarioJpa usuario;

    public SolicitacaoTrocaSenhaUsuarioJpa(Long id, String novaSenha, SolicitacaoJpa solicitacao, UsuarioJpa usuario) {
        String message = "";

        try {
            validarNovaSenha(novaSenha);
        }
        catch (RuntimeException e) {
            message = message + " " + e.getMessage();
        }

        try {
            validarSolicitacao(solicitacao);
        }
        catch (RuntimeException e) {
            message = message + " " + e.getMessage();
        }

        try {
            validarUsuario(usuario);
        }
        catch (RuntimeException e) {
            message = message + " " + e.getMessage();
        }

        if (!message.isEmpty())
            throw new BadJpaArgumentException(message);

        this.id = id;
        this.novaSenha = novaSenha;
        this.solicitacao = solicitacao;
        this.usuario = usuario;
    }

    private void validarNovaSenha(String senha) {
        if (Objects.isNull(senha))
            throw new BadJpaArgumentException("A solicitação de troca de senha do usuário deve possuir uma nova senha para ser armazenada no banco de dados.");

        if (senha.length() > 255)
            throw new BadJpaArgumentException("Falha ao gerar senha criptografada do usuário, favor contactar o administrador.");
    }

    private void validarSolicitacao(SolicitacaoJpa solicitacao) {
        if (Objects.isNull(solicitacao))
            throw new BadJpaArgumentException("A solicitação de troca de senha do usuário deve possuir uma solicitação para ser armazenada no banco de dados.");
    }

    private void validarUsuario(UsuarioJpa usuario) {
        if (Objects.isNull(usuario))
            throw new BadJpaArgumentException("A solicitação de troca de senha do usuário deve possuir um usuario para ser armazenada no banco de dados.");
    }
}
