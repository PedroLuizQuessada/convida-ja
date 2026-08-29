package com.example.convidaja.infrastructure.input.primefaces.controllers;

import com.example.convidaja.datasources.EventoDataSource;
import com.example.convidaja.dtos.requests.*;
import com.example.convidaja.dtos.responses.EventoPageResponse;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.enums.CampoOrdenacaoEventoEnum;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.exceptions.NaoEncontradoException;
import com.example.convidaja.infrastructure.input.primefaces.utils.PrimeFacesUtil;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.primefaces.PrimeFaces;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.*;
import org.springframework.context.annotation.Profile;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Slf4j
@Named("eventoController")
@ViewScoped
@Profile("primefaces")
public class EventoController {

    private final com.example.convidaja.controllers.EventoController eventoController;

    @Getter
    private Boolean visualizacaoAgenda;

    @Getter
    @Setter
    private EventoPageResponse eventoPageResponse;

    @Getter
    private LazyDataModel<EventoResponse> eventos;

    private static final Long DURACAO_HORAS = 1L;

    @Getter
    @Setter
    private List<EventoResponse> listEventoResponse;

    @Getter
    private ScheduleModel agendaModel;

    @Getter
    @Setter
    private LocalDate dataFiltro;

    @Getter
    private String dialogHeader;

    private Long id;

    @Getter
    @Setter
    private String nome;

    @Getter
    @Setter
    private LocalDateTime data;

    @Getter
    @Setter
    private String endereco;

    @Inject
    public EventoController(EventoDataSource eventoDataSource) {
        this.eventoController = new com.example.convidaja.controllers.EventoController(eventoDataSource);
    }

    public void init() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        if (this.visualizacaoAgenda == null) {
            String agenda = context
                    .getExternalContext()
                    .getRequestParameterMap()
                    .get("agenda");
            this.visualizacaoAgenda = agenda != null;
        }

        String acessoNegado = context
                .getExternalContext()
                .getRequestParameterMap()
                .get("acessoNegado");

        String naoEncontrado = context
                .getExternalContext()
                .getRequestParameterMap()
                .get("naoEncontrado");

        if (acessoNegado != null) {
            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_WARN,
                            "Atenção",
                            "Você não possui autorização para acessar este recurso."
                    )
            );
        }

        if (naoEncontrado != null) {
            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_WARN,
                            "Atenção",
                            "Recurso não encontrado."
                    )
            );
        }

        if (!visualizacaoAgenda) {
            eventos = new LazyDataModel<>() {

                @Override
                public List<EventoResponse> load(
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
                    String endereco = PrimeFacesUtil.obterFiltro(filterBy, "endereco");

                    eventoPageResponse =
                            eventoController.getEventos(
                                    new GetEventosRequest(
                                            page,
                                            pageSize,
                                            nome,
                                            dataFiltro,
                                            endereco,
                                            CampoOrdenacaoEventoEnum.get(sort),
                                            direction == null || direction.contains("asc")
                                    )
                            );

                    setRowCount(
                            Math.toIntExact(eventoPageResponse.getTotalElements())
                    );

                    return eventoPageResponse.getContent();
                }

                @Override
                public int count(Map<String, FilterMeta> filterBy) {
                    return Math.toIntExact(eventoPageResponse != null
                            ? eventoPageResponse.getTotalElements()
                            : 0);
                }
            };
        }
        else if (agendaModel == null) {
            agendaModel = new LazyScheduleModel() {

                @Override
                public void loadEvents(LocalDateTime start, LocalDateTime end) {
                    listEventoResponse =
                            eventoController.getEventosByDate(start, end);

                    for (EventoResponse evento : listEventoResponse) {

                        addEvent(DefaultScheduleEvent.builder()
                                .id(evento.id().toString())
                                .title(evento.nome())
                                .startDate(evento.data())
                                .endDate(evento.data().plusHours(DURACAO_HORAS))
                                .description(evento.endereco())
                                .build());
                    }
                }
            };
        }
    }

    public void abrirEventoDialog() {
        this.dialogHeader = "Adicionar evento";
        this.id = null;
        this.nome = null;
        this.data = null;
        this.endereco = null;
    }

    public void abrirEventoDialog(EventoResponse evento) {
        this.dialogHeader = "Editar evento";
        this.id = evento.id();
        this.nome = evento.nome();
        this.data = evento.data();
        this.endereco = evento.endereco();
    }

    public void selecionarEvento(SelectEvent<?> selectEvent) {
        ScheduleEvent<?> evento =
                (ScheduleEvent<?>) selectEvent.getObject();

        this.dialogHeader = "Editar evento";
        this.id = Long.valueOf(evento.getId());
        this.nome = evento.getTitle();
        this.data = evento.getStartDate();
        this.endereco = evento.getDescription();
    }

    public void adicionarEvento() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            eventoController.criarEvento(new CriarEventoRequest(nome, data, endereco));

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Evento criado com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaEventos').getPaginator().setPage(0);"
            );

            PrimeFaces.current().executeScript(
                    "PF('eventoDialog').hide();"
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

    public void editarEvento() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            eventoController.atualizarEvento(id, new AtualizarEventoRequest(nome, data, endereco));

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Evento atualizado com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaEventos').getPaginator().setPage(0);"
            );

            PrimeFaces.current().executeScript(
                    "PF('eventoDialog').hide();"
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

    public void excluirEvento(Long id) {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            eventoController.apagarEvento(id);

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Evento apagado com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaEventos').getPaginator().setPage(0);"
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

    public void excluirEvento() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            eventoController.apagarEvento(id);

            this.id = null;
            this.nome = null;
            this.data = null;
            this.endereco = null;

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Evento apagado com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaEventos').getPaginator().setPage(0);"
            );

            PrimeFaces.current().executeScript(
                    "PF('eventoDialog').hide();"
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

    public void consultarConvidados(Long eventoId) throws IOException {
        FacesContext context =
                FacesContext.getCurrentInstance();

        String contextPath =
                context.getExternalContext().getRequestContextPath();

        context.getExternalContext()
                .redirect(contextPath + "/convidados.xhtml?eventoId=" + eventoId);
    }

    public void consultarConvidados() throws IOException {
        FacesContext context =
                FacesContext.getCurrentInstance();

        String contextPath =
                context.getExternalContext().getRequestContextPath();

        context.getExternalContext()
                .redirect(contextPath + "/convidados.xhtml?eventoId=" + this.id);
    }
}
