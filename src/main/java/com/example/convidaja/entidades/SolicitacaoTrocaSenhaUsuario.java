package com.example.convidaja.entidades;

import com.example.convidaja.exceptions.BadArgumentException;
import lombok.Getter;

import java.util.Objects;

@Getter
public class SolicitacaoTrocaSenhaUsuario {
    private final Long id;
    private final String novaSenha;
    private final Solicitacao solicitacao;
    private final Usuario usuario;

    public SolicitacaoTrocaSenhaUsuario(Long id, String novaSenha, Solicitacao solicitacao, Usuario usuario) {
        String mensagemErro = "";

        try {
            validarSolicitacao(solicitacao);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            validarUsuario(usuario);
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        if (!mensagemErro.isEmpty())
            throw new BadArgumentException(mensagemErro);

        this.id = id;
        this.novaSenha = novaSenha;
        this.solicitacao = solicitacao;
        this.usuario = usuario;
    }

    private void validarSolicitacao(Solicitacao solicitacao) {
        if (Objects.isNull(solicitacao))
            throw new BadArgumentException("A solicitação de troca de senha do usuário deve possuir uma solicitação.");
    }

    private void validarUsuario(Usuario usuario) {
        if (Objects.isNull(usuario))
            throw new BadArgumentException("A solicitação de troca de senha do usuário deve possuir um usuário.");
    }
}
