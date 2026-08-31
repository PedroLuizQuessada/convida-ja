package com.example.convidaja.infrastructure.input.primefaces.controllers;

import com.example.convidaja.datasources.ArquivoConvidadosDataSource;
import com.example.convidaja.datasources.ConvidadoDataSource;
import com.example.convidaja.datasources.EventoDataSource;
import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.dtos.ArquivoDto;
import com.example.convidaja.dtos.requests.*;
import com.example.convidaja.dtos.responses.ConvidadoPageResponse;
import com.example.convidaja.dtos.responses.ConvidadoResponse;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.enums.CampoOrdenacaoConvidadoEnum;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.exceptions.NaoEncontradoException;
import com.example.convidaja.infrastructure.input.primefaces.utils.PrimeFacesUtil;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.primefaces.PrimeFaces;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.primefaces.model.file.UploadedFile;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Slf4j
@Named("convidadoController")
@ViewScoped
@Profile("primefaces")
public class ConvidadoController {

    @Value("${convite-url}")
    private String conviteUrl;

    private final com.example.convidaja.controllers.ConvidadoController convidadoController;

    private Long eventoId;

    @Getter
    private String eventoNome;

    private LocalDateTime eventoDataInicio;

    private LocalDateTime eventoDataFim;

    private String eventoEndereco;

    private String eventoMensagemConvite;

    @Getter
    private String arquivoConvidadosExtensao;

    @Getter
    private String arquivoConvidadosFormato;

    @Getter
    private ArquivoDto arquivoConvidadosInvalidos;

    @Setter
    @Getter
    private ConvidadoPageResponse convidadoPageResponse;

    @Getter
    private LazyDataModel<ConvidadoResponse> convidados;

    @Getter
    @Setter
    private LocalDate dataRespostaFiltro;

    @Getter
    private String dialogHeader;

    private Long id;

    @Setter
    @Getter
    private String nome;

    @Setter
    @Getter
    private String email;

    @Setter
    @Getter
    private Boolean confirmado;

    @Getter
    @Setter
    private LocalDateTime dataResposta;

    @Setter
    @Getter
    private Boolean notificar;

    @Setter
    @Getter
    private Boolean notificarRemocao;

    @Inject
    public ConvidadoController(ConvidadoDataSource convidadoDataSource, EventoDataSource eventoDataSource, NotificacaoDataSource notificacaoDataSource, ArquivoConvidadosDataSource arquivoConvidadosDataSource) {
        this.convidadoController = new com.example.convidaja.controllers.ConvidadoController(convidadoDataSource, eventoDataSource, notificacaoDataSource, arquivoConvidadosDataSource);
    }

    public void init() throws IOException {

        if (this.eventoId == null) {
            FacesContext context =
                    FacesContext.getCurrentInstance();

            String eventoId = context
                    .getExternalContext()
                    .getRequestParameterMap()
                    .get("eventoId");

            try {
                this.eventoId = Long.parseLong(eventoId);
                EventoResponse evento = convidadoController.getEvento(this.eventoId);
                this.eventoNome = evento.nome();
                this.eventoDataInicio = evento.dataInicio();
                this.eventoDataFim = evento.dataFim();
                this.eventoEndereco = evento.endereco();
                this.eventoMensagemConvite = evento.mensagemConvite();
                this.arquivoConvidadosExtensao = this.convidadoController.getArquivoConvidadosExtensao();
                this.arquivoConvidadosFormato = this.convidadoController.getArquivoConvidadosFormato();
            }
            catch (NumberFormatException | NaoEncontradoException ex) {
                String contextPath =
                        context.getExternalContext().getRequestContextPath();

                context.getExternalContext()
                        .redirect(contextPath + "/eventos.xhtml?naoEncontrado");
            }
        }

        convidados = new LazyDataModel<>() {

            @Override
            public List<ConvidadoResponse> load(
                    int first,
                    int pageSize,
                    Map<String, SortMeta> sortBy,
                    Map<String, FilterMeta> filterBy) {

                int page = first / pageSize;

                String sort = null;
                String direction = null;

                if (sortBy != null && !sortBy.isEmpty()) {

                    SortMeta sortMeta =
                            sortBy.values().iterator().next();

                    sort = sortMeta.getField();

                    direction = sortMeta.getOrder()
                            .name()
                            .toLowerCase();
                }

                String nome = PrimeFacesUtil.obterFiltro(filterBy, "nome");
                String email = PrimeFacesUtil.obterFiltro(filterBy, "email");
                String confirmado = PrimeFacesUtil.obterFiltro(filterBy, "confirmado");

                convidadoPageResponse =
                        convidadoController.getConvidados(
                                new GetConvidadosRequest(
                                        page,
                                        pageSize,
                                        getEventoId(),
                                        nome,
                                        email,
                                        confirmado == null ? null : confirmado.equalsIgnoreCase("true"),
                                        dataRespostaFiltro,
                                        CampoOrdenacaoConvidadoEnum.get(sort),
                                        direction == null || direction.contains("asc")
                                )
                        );

                setRowCount(
                        Math.toIntExact(convidadoPageResponse.getTotalElements())
                );

                return convidadoPageResponse.getContent();
            }

            @Override
            public int count(Map<String, FilterMeta> filterBy) {
                return Math.toIntExact(convidadoPageResponse != null
                        ? convidadoPageResponse.getTotalElements()
                        : 0);
            }
        };
    }

    public void abrirConvidadoDialog() {
        this.dialogHeader = "Adicionar convidado";
        this.id = null;
        this.nome = null;
        this.email = null;
        this.confirmado = null;
        this.dataResposta = null;
        this.notificar = null;
    }

    public void abrirConvidadoDialog(ConvidadoResponse convidado) {
        this.dialogHeader = "Editar convidado";
        this.id = convidado.id();
        this.nome = convidado.nome();
        this.email = convidado.email();
        this.confirmado = convidado.confirmado();
        this.dataResposta = convidado.dataResposta();
    }

    public void abrirExcluirConvidadoDialog(Long id) {
        this.id = id;
        this.notificarRemocao = null;
    }

    public void notificarConvidado(ConvidadoResponse convidado) {
        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            convidadoController.notificarConvidado(conviteUrl,
                    new NotificarConvidadoRequest(
                            convidado.id(),
                            convidado.email(),
                            eventoMensagemConvite,
                            eventoNome,
                            eventoDataInicio,
                            eventoDataFim,
                            eventoEndereco));

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Convidado notificado com sucesso."
                    )
            );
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
        }
    }

    public void adicionarConvidados(FileUploadEvent event) throws IOException {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            UploadedFile file = event.getFile();
            byte[] bytes = file.getContent();
            ByteArrayInputStream inputStream = new ByteArrayInputStream(bytes);
            this.arquivoConvidadosInvalidos = convidadoController.adicionarConvidados(conviteUrl, eventoId, inputStream);

            if (this.arquivoConvidadosInvalidos == null) {
                context.addMessage(
                        null,
                        new FacesMessage(
                                FacesMessage.SEVERITY_INFO,
                                "Sucesso",
                                "Convidados adicionados com sucesso."
                        )
                );
            }
            else {
                context.addMessage(
                        null,
                        new FacesMessage(
                                FacesMessage.SEVERITY_WARN,
                                "Atenção",
                                "Alguns convidados não foram adicionados. Baixe o arquivo de convidados inválidos para mais detalhes."
                        )
                );
            }

            PrimeFaces.current().executeScript(
                    "PF('tabelaConvidados').getPaginator().setPage(0);"
            );
        }
        catch (NaoEncontradoException e) {
            String contextPath =
                    context.getExternalContext().getRequestContextPath();

            context.getExternalContext()
                    .redirect(contextPath + "/eventos.xhtml?naoEncontrado");
        }
    }

    public void adicionarConvidado() throws IOException {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            convidadoController.adicionarConvidado(conviteUrl, new AdicionarConvidadoRequest(eventoId, nome, email, confirmado, notificar));

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Convidado adicionado com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaConvidados').getPaginator().setPage(0);"
            );

            PrimeFaces.current().executeScript(
                    "PF('convidadoDialog').hide();"
            );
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
        }
        catch (NaoEncontradoException e) {
            String contextPath =
                    context.getExternalContext().getRequestContextPath();

            context.getExternalContext()
                    .redirect(contextPath + "/eventos.xhtml?naoEncontrado");
        }
    }

    public void editarConvidado() throws IOException {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            convidadoController.atualizarConvidado(id, new AtualizarConvidadoRequest(nome, email, confirmado));

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Convidado atualizado com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaConvidados').getPaginator().setPage(0);"
            );

            PrimeFaces.current().executeScript(
                    "PF('convidadoDialog').hide();"
            );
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
        }
        catch (NaoEncontradoException e) {
            String contextPath =
                    context.getExternalContext().getRequestContextPath();

            context.getExternalContext()
                    .redirect(contextPath + "/eventos.xhtml?naoEncontrado");
        }
    }

    public void excluirConvidado() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            convidadoController.removerConvidado(new RemoverConvidadoRequest(id, notificarRemocao));

            this.id = null;
            this.notificarRemocao = null;

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Convidado removido com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaConvidados').getPaginator().setPage(0);"
            );

            PrimeFaces.current().executeScript(
                    "PF('convidadoDialog').hide();"
            );

            PrimeFaces.current().executeScript(
                    "PF('removerConvidadoDialog').hide();"
            );
        }
        catch (NaoEncontradoException e) {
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

    public void baixarArquivoConvidados() throws IOException {

        ArquivoDto arquivoDto = convidadoController.gerarArquivoConvidados(this.eventoId);
        downloadArquivo(arquivoDto, this.eventoNome);
    }

    public void baixarArquivoConvidadosInvalidos() throws IOException {
        downloadArquivo(this.arquivoConvidadosInvalidos, this.eventoNome + "-inválidos");
    }

    public String getArquivoConvidadosExtensaoFormatada() {
        return this.arquivoConvidadosExtensao.replace(".", "");
    }

    private Long getEventoId() {
        return eventoId;
    }

    private void downloadArquivo(ArquivoDto arquivoDto, String nomeArquivo) throws IOException {
        ByteArrayInputStream arquivo = arquivoDto.file();

        byte[] bytes = arquivo.readAllBytes();

        FacesContext context = FacesContext.getCurrentInstance();
        ExternalContext externalContext = context.getExternalContext();

        externalContext.responseReset();

        externalContext.setResponseContentType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        );

        externalContext.setResponseHeader(
                "Content-Disposition",
                String.format("attachment; filename=\"convidados-%s%s\"", nomeArquivo, arquivoDto.extensao())
        );

        externalContext.setResponseContentLength(bytes.length);

        externalContext.getResponseOutputStream().write(bytes);
        externalContext.getResponseOutputStream().flush();

        context.responseComplete();
    }

}
