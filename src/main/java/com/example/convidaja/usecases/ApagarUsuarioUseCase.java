package com.example.convidaja.usecases;

import com.example.convidaja.entidades.Notificacao;
import com.example.convidaja.entidades.Usuario;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.gateways.UsuarioGateway;
import com.example.convidaja.mappers.NotificacaoMapper;

public class ApagarUsuarioUseCase {

    private static final String ASSUNTO_NOTIFICACAO = "Usuário Convida Já apagado.";
    private static final String MENSAGEM_NOTIFICACAO = "Seu usuário do Convida Já foi apagado com sucesso.";
    private final UsuarioGateway usuarioGateway;
    private final NotificacaoGateway notificacaoGateway;

    public ApagarUsuarioUseCase(UsuarioGateway usuarioGateway, NotificacaoGateway notificacaoGateway) {
        this.usuarioGateway = usuarioGateway;
        this.notificacaoGateway = notificacaoGateway;
    }

    public void executar(Long id) {
        Usuario usuario = usuarioGateway.getUsuarioById(id);
        usuarioGateway.deleteUsuarioById(usuario.getId());

        Notificacao notificacao = NotificacaoMapper.toEntidade(usuario.getEmail(), ASSUNTO_NOTIFICACAO, MENSAGEM_NOTIFICACAO);
        notificacaoGateway.enviarNotificacao(NotificacaoMapper.toDto(notificacao));
    }
}
