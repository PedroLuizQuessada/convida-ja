package com.example.convidaja.infrastructure.input.primefaces.controllers;

import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.datasources.UsuarioDataSource;
import com.example.convidaja.dtos.requests.AtualizarUsuarioRequest;
import com.example.convidaja.dtos.requests.CriarUsuarioRequest;
import com.example.convidaja.dtos.requests.GetUsuariosRequest;
import com.example.convidaja.dtos.responses.UsuarioPageResponse;
import com.example.convidaja.dtos.responses.UsuarioResponse;
import com.example.convidaja.enums.CampoOrdenacaoUsuarioEnum;
import com.example.convidaja.enums.TipoUsuarioEnum;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.exceptions.NaoEncontradoException;
import com.example.convidaja.infrastructure.input.primefaces.utils.PrimeFacesUtil;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.primefaces.PrimeFaces;
import org.primefaces.model.FilterMeta;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortMeta;
import org.springframework.context.annotation.Profile;

import java.util.List;
import java.util.Map;

@Slf4j
@Named("usuarioController")
@ViewScoped
@Profile("primefaces")
public class UsuarioController {

    private final com.example.convidaja.controllers.UsuarioController usuarioController;

    @Setter
    @Getter
    private UsuarioPageResponse usuarioPageResponse;

    @Getter
    private LazyDataModel<UsuarioResponse> usuarios;

    @Getter
    private String dialogHeader;

    private Long id;

    @Setter
    @Getter
    private String email;

    @Setter
    @Getter
    private String senha;

    @Setter
    @Getter
    private TipoUsuarioEnum tipo;

    @Inject
    public UsuarioController(UsuarioDataSource usuarioDataSource, NotificacaoDataSource notificacaoDataSource) {
        this.usuarioController = new com.example.convidaja.controllers.UsuarioController(usuarioDataSource, notificacaoDataSource);
    }

    @PostConstruct
    public void init() {

        usuarios = new LazyDataModel<>() {

            @Override
            public List<UsuarioResponse> load(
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

                String email = PrimeFacesUtil.obterFiltro(filterBy, "email");
                String tipo = PrimeFacesUtil.obterFiltro(filterBy, "tipo");

                usuarioPageResponse =
                        usuarioController.getUsuarios(
                                new GetUsuariosRequest(
                                        page,
                                        pageSize,
                                        email,
                                        TipoUsuarioEnum.get(tipo),
                                        CampoOrdenacaoUsuarioEnum.get(sort),
                                        direction == null || direction.contains("asc")
                                )
                        );

                setRowCount(
                        Math.toIntExact(usuarioPageResponse.getTotalElements())
                );

                return usuarioPageResponse.getContent();
            }

            @Override
            public int count(Map<String, FilterMeta> filterBy) {
                return Math.toIntExact(usuarioPageResponse != null
                        ? usuarioPageResponse.getTotalElements()
                        : 0);
            }
        };
    }

    public void abrirUsuarioDialog() {
        this.dialogHeader = "Adicionar usuário";
        this.id = null;
        this.email = null;
        this.senha = null;
        this.tipo = null;
    }

    public void abrirUsuarioDialog(UsuarioResponse usuario) {
        this.dialogHeader = "Editar usuário";
        this.id = usuario.id();
        this.email = usuario.email();
        this.senha = null;
        this.tipo = usuario.tipo();
    }

    public void abrirExcluirUsuarioDialog(UsuarioResponse usuario) {
        this.id = usuario.id();
        this.email = usuario.email();
        this.senha = null;
        this.tipo = usuario.tipo();
    }

    public void adicionarUsuario() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            usuarioController.criarUsuario(new CriarUsuarioRequest(email, senha, tipo));

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Usuário criado com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaUsuarios').getPaginator().setPage(0);"
            );

            PrimeFaces.current().executeScript(
                    "PF('usuarioDialog').hide();"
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

    public void editarUsuario() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            usuarioController.atualizarUsuario(id, new AtualizarUsuarioRequest(email, tipo));

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Usuário atualizado com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaUsuarios').getPaginator().setPage(0);"
            );

            PrimeFaces.current().executeScript(
                    "PF('usuarioDialog').hide();"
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

    public void excluirUsuario() {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            usuarioController.apagarUsuario(id);

            this.id = null;
            this.email = null;
            this.senha = null;
            this.tipo = null;

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Usuário apagado com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaUsuarios').getPaginator().setPage(0);"
            );

            PrimeFaces.current().executeScript(
                    "PF('usuarioDialog').hide();"
            );

            PrimeFaces.current().executeScript(
                    "PF('excluirUsuarioDialog').hide();"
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

    public void desbloquearUsuario(String email) {

        FacesContext context =
                FacesContext.getCurrentInstance();

        try {
            usuarioController.resetarTentativasLogin(email);

            context.addMessage(
                    null,
                    new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Sucesso",
                            "Usuário desbloqueado com sucesso."
                    )
            );

            PrimeFaces.current().executeScript(
                    "PF('tabelaUsuarios').getPaginator().setPage(0);"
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

    public TipoUsuarioEnum[] getTiposUsuario() {
        return TipoUsuarioEnum.values();
    }

    public TipoUsuarioEnum[] getTiposUsuarioCriaveis() {
        return TipoUsuarioEnum.getTiposUsuarioCriaveis();
    }
}
