package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.CriarUsuarioRequest;
import com.example.convidaja.entidades.Notificacao;
import com.example.convidaja.entidades.Usuario;
import com.example.convidaja.enums.TipoUsuarioEnum;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.gateways.UsuarioGateway;
import com.example.convidaja.mappers.NotificacaoMapper;
import com.example.convidaja.mappers.UsuarioMapper;

public class CriarUsuarioUseCase {

    private static final String ASSUNTO_NOTIFICACAO = "Criação do usuário Convida Já.";
    private static final String MENSAGEM_NOTIFICACAO = "Seu usuário do Convida Já foi criado com sucesso.";
    private final UsuarioGateway usuarioGateway;
    private final NotificacaoGateway notificacaoGateway;

    public CriarUsuarioUseCase(UsuarioGateway usuarioGateway, NotificacaoGateway notificacaoGateway) {
        this.usuarioGateway = usuarioGateway;
        this.notificacaoGateway = notificacaoGateway;
    }

    public Usuario executar(CriarUsuarioRequest criarUsuarioRequest, Boolean permiteAdmin) {
        if (!permiteAdmin && criarUsuarioRequest.tipo().equals(TipoUsuarioEnum.ADMIN))
            throw new BadArgumentException("Criação de usuário ADMIN não permitida.");

        Usuario usuario = UsuarioMapper.toEntidade(criarUsuarioRequest);

        if (usuarioGateway.countByEmail(criarUsuarioRequest.email()) > 0) {
            throw new BadArgumentException("E-mail já está sendo utilizado.");
        }

        Usuario usuarioCriado = usuarioGateway.saveUsuario(UsuarioMapper.toDto(usuario));

        Notificacao notificacao = NotificacaoMapper.toEntidade(usuario.getEmail(), ASSUNTO_NOTIFICACAO, MENSAGEM_NOTIFICACAO);
        notificacaoGateway.enviarNotificacao(NotificacaoMapper.toDto(notificacao));

        return usuarioCriado;
    }
}
