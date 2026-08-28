package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.CriarSolicitacaoTrocaSenhaUsuarioRequest;
import com.example.convidaja.entidades.Notificacao;
import com.example.convidaja.entidades.Solicitacao;
import com.example.convidaja.entidades.SolicitacaoTrocaSenhaUsuario;
import com.example.convidaja.entidades.Usuario;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.gateways.SolicitacaoGateway;
import com.example.convidaja.gateways.UsuarioGateway;
import com.example.convidaja.mappers.NotificacaoMapper;
import com.example.convidaja.mappers.SolicitacaoMapper;

public class CriarSolicitacaoTrocaSenhaUsuarioUseCase {

    private static final String ASSUNTO_NOTIFICACAO = "Solicitação de troca de senha do usuário Convida Já.";
    private static final String MENSAGEM_NOTIFICACAO = "O código para troca de senha do seu usuário do Convida Já é %s.";
    private final UsuarioGateway usuarioGateway;
    private final SolicitacaoGateway solicitacaoGateway;
    private final NotificacaoGateway notificacaoGateway;

    public CriarSolicitacaoTrocaSenhaUsuarioUseCase(UsuarioGateway usuarioGateway, SolicitacaoGateway solicitacaoGateway, NotificacaoGateway notificacaoGateway) {
        this.usuarioGateway = usuarioGateway;
        this.solicitacaoGateway = solicitacaoGateway;
        this.notificacaoGateway = notificacaoGateway;
    }

    public SolicitacaoTrocaSenhaUsuario executar(CriarSolicitacaoTrocaSenhaUsuarioRequest criarSolicitacaoTrocaSenhaUsuarioRequest) {
        if (!criarSolicitacaoTrocaSenhaUsuarioRequest.novaSenha().equals(criarSolicitacaoTrocaSenhaUsuarioRequest.confirmarNovaSenha()))
            throw new BadArgumentException("As senhas não coincidem.");

        Usuario.validarSenha(criarSolicitacaoTrocaSenhaUsuarioRequest.novaSenha());
        Usuario usuario = usuarioGateway.getUsuarioByEmail(criarSolicitacaoTrocaSenhaUsuarioRequest.email());
        usuario.setSenha(criarSolicitacaoTrocaSenhaUsuarioRequest.novaSenha(), true);
        Solicitacao solicitacao = new Solicitacao(criarSolicitacaoTrocaSenhaUsuarioRequest.email());
        SolicitacaoTrocaSenhaUsuario solicitacaoTrocaSenhaUsuario = SolicitacaoMapper.toEntidade(solicitacao, usuario);

        SolicitacaoTrocaSenhaUsuario solicitacaoTrocaSenhaUsuarioCriada =
                solicitacaoGateway.criarSolicitacaoTrocaSenhaUsuario(SolicitacaoMapper.toDto(solicitacaoTrocaSenhaUsuario));

        Notificacao notificacao = NotificacaoMapper.toEntidade(solicitacaoTrocaSenhaUsuarioCriada.getUsuario().getEmail(), ASSUNTO_NOTIFICACAO, String.format(MENSAGEM_NOTIFICACAO, solicitacaoTrocaSenhaUsuarioCriada.getSolicitacao().getCodigo()));
        notificacaoGateway.enviarNotificacao(NotificacaoMapper.toDto(notificacao));

        return solicitacaoTrocaSenhaUsuarioCriada;
    }
}
