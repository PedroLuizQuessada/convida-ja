package com.example.convidaja.infrastructure.input.primefaces.controllers;

import com.example.convidaja.controllers.SolicitacaoController;
import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.datasources.SolicitacaoDataSource;
import com.example.convidaja.datasources.UsuarioDataSource;
import com.example.convidaja.dtos.requests.ConsumirSolicitacaoRequest;
import com.example.convidaja.dtos.requests.CriarSolicitacaoTrocaSenhaUsuarioRequest;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.exceptions.NaoEncontradoException;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.primefaces.PrimeFaces;
import org.springframework.context.annotation.Profile;

@Slf4j
@Named("loginController")
@ViewScoped
@Profile("primefaces")
public class LoginController {

    private final SolicitacaoController solicitacaoController;

    @Setter
    @Getter
    private String emailRecuperacao;

    @Setter
    @Getter
    private String novaSenha;

    @Setter
    @Getter
    private String novaSenhaConfirmacao;

    @Setter
    @Getter
    private String codigoRecuperacao;

    @Inject
    public LoginController(SolicitacaoDataSource solicitacaoDataSource, UsuarioDataSource usuarioDataSource, NotificacaoDataSource notificacaoDataSource) {
        this.solicitacaoController = new SolicitacaoController(solicitacaoDataSource, usuarioDataSource, notificacaoDataSource);
    }

    public void init() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        String error = context
                .getExternalContext()
                .getRequestParameterMap()
                .get("error");

        String logout = context
                .getExternalContext()
                .getRequestParameterMap()
                .get("logout");

        String sessaoExpirada = context
                .getExternalContext()
                .getRequestParameterMap()
                .get("sessaoExpirada");

        String naoEncontrado = context
                .getExternalContext()
                .getRequestParameterMap()
                .get("naoEncontrado");

        if (error != null) {

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Erro no login",
                            "E-mail ou senha inválidos."
                    )
            );
        }

        if (logout != null) {

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Logout realizado",
                            "Você saiu do sistema."
                    )
            );
        }

        if (sessaoExpirada != null) {

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_WARN,
                            "Sessão expirada",
                            "Sua sessão expirou. Faça login novamente."
                    )
            );
        }

        if (naoEncontrado != null) {

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_WARN,
                            "Não encontrado",
                            "Recurso não encontrado."
                    )
            );
        }
    }

    public void recuperarSenha() {
        this.emailRecuperacao = null;
        this.novaSenha = null;
        this.novaSenhaConfirmacao = null;
    }

    public void enviarCodigo() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            solicitacaoController.criarSolicitacaoTrocaSenhaUsuario(new CriarSolicitacaoTrocaSenhaUsuarioRequest(emailRecuperacao, novaSenha, novaSenhaConfirmacao));
        }
        catch (BadArgumentException e) {
            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Erro",
                            e.getMessage()
                    )
            );
            return;
        }
        catch (NaoEncontradoException ignored) {

        }

        context.addMessage(
                null,
                new FacesMessage(
                        FacesMessage.SEVERITY_INFO,
                        "Sucesso",
                        "Código enviado ao e-mail informado para concluir a atualização da senha."
                )
        );

        this.codigoRecuperacao = null;

        PrimeFaces.current().executeScript(
                "PF('recuperacaoSenhaDialog').hide();"
        );

        PrimeFaces.current().executeScript(
                "PF('codigoRecuperacaoSenhaDialog').show();"
        );
    }

    public void trocarSenha() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            solicitacaoController.trocarSenhaUsuario(new ConsumirSolicitacaoRequest(emailRecuperacao, codigoRecuperacao));
            PrimeFaces.current().executeScript(
                    "PF('codigoRecuperacaoSenhaDialog').hide();"
            );
            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Senha atualizada com sucesso."
                    )
            );
        }
        catch (BadArgumentException | NaoEncontradoException e) {
            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Erro",
                            e.getMessage()
                    )
            );
        }
    }
}
