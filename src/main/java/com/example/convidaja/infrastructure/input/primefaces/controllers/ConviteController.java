package com.example.convidaja.infrastructure.input.primefaces.controllers;

import com.example.convidaja.datasources.ConvidadoDataSource;
import com.example.convidaja.datasources.EventoDataSource;
import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.dtos.requests.ResponderConviteRequest;
import com.example.convidaja.dtos.responses.ConvidadoResponse;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.exceptions.NaoEncontradoException;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;

import java.io.IOException;

@Slf4j
@Named("conviteController")
@ViewScoped
@Profile("primefaces")
public class ConviteController {

    private final com.example.convidaja.controllers.ConviteController conviteController;

    private Long convidadoId;

    private String convidadoEmail;

    @Getter
    private String header;

    @Getter
    private Boolean confirmacaoDesabilitada;

    @Inject
    public ConviteController(ConvidadoDataSource convidadoDataSource, EventoDataSource eventoDataSource, NotificacaoDataSource notificacaoDataSource) {
        this.conviteController = new com.example.convidaja.controllers.ConviteController(convidadoDataSource, eventoDataSource, notificacaoDataSource);
    }

    public void init() throws IOException {
        if (this.convidadoId == null && this.convidadoEmail == null) {
            FacesContext context =
                    FacesContext.getCurrentInstance();

            String convidadoId = context
                    .getExternalContext()
                    .getRequestParameterMap()
                    .get("convidadoId");

            String convidadoEmail = context
                    .getExternalContext()
                    .getRequestParameterMap()
                    .get("convidadoEmail");

            try {
                this.convidadoId = Long.parseLong(convidadoId);
                this.convidadoEmail = convidadoEmail;
                ConvidadoResponse convidado = conviteController.getConvidadoByIdAndEmail(this.convidadoId, this.convidadoEmail);
                EventoResponse evento = conviteController.getEvento(convidado.evento());
                this.header = String.format("Você foi convidado para %s que acontecerá das %s até às %s. O evento acontecerá em %s.", evento.nome(), evento.dataInicioFormatada(), evento.dataFimFormatada(), evento.endereco());
                this.confirmacaoDesabilitada = false;
            }
            catch (NumberFormatException | NaoEncontradoException ex) {
                String contextPath =
                        context.getExternalContext().getRequestContextPath();

                context.getExternalContext()
                        .redirect(contextPath + "/login.xhtml?naoEncontrado");
            }
        }
    }

    public void responderConvite(Boolean aceite) throws IOException {
        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            conviteController.responderConvite(new ResponderConviteRequest(this.convidadoId, this.convidadoEmail, aceite));
            this.confirmacaoDesabilitada = true;

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Resposta enviada com sucesso."
                    )
            );
        }
        catch (NaoEncontradoException ex) {

            String contextPath =
                    context.getExternalContext().getRequestContextPath();

            context.getExternalContext()
                    .redirect(contextPath + "/login.xhtml?naoEncontrado");
        }
    }

}
