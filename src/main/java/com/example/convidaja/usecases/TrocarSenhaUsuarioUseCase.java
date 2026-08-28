package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.ConsumirSolicitacaoRequest;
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
import com.example.convidaja.mappers.UsuarioMapper;

import java.util.List;
import java.util.Objects;

public class TrocarSenhaUsuarioUseCase {

    private static final String ASSUNTO_NOTIFICACAO = "Troca de senha do usuário Convida Já.";
    private static final String MENSAGEM_NOTIFICACAO = "A senha do seu usuário do Convida Já foi atualizada com sucesso.";

    private final SolicitacaoGateway solicitacaoGateway;
    private final UsuarioGateway usuarioGateway;
    private final NotificacaoGateway notificacaoGateway;

    public TrocarSenhaUsuarioUseCase(SolicitacaoGateway solicitacaoGateway, UsuarioGateway usuarioGateway, NotificacaoGateway notificacaoGateway) {
        this.solicitacaoGateway = solicitacaoGateway;
        this.usuarioGateway = usuarioGateway;
        this.notificacaoGateway = notificacaoGateway;
    }

    public Usuario executar(ConsumirSolicitacaoRequest consumirSolicitacaoRequest) {
        List<Solicitacao> solicitacaoList = solicitacaoGateway.getSolicitacoesByCodigoAndEmail(consumirSolicitacaoRequest.codigo(), consumirSolicitacaoRequest.email());

        if (Objects.isNull(solicitacaoList) || solicitacaoList.isEmpty())
            throw new BadArgumentException("Código inválido.");

        for (Solicitacao solicitacao : solicitacaoList) {
            SolicitacaoTrocaSenhaUsuario solicitacaoTrocaSenhaUsuario =
                    solicitacaoGateway.getSolicitacaoTrocaSenhaUsuarioBySolicitacaoId(solicitacao.getId());
            Usuario usuario = usuarioGateway.getUsuarioByEmail(solicitacaoTrocaSenhaUsuario.getUsuario().getEmail());

            usuario.setSenha(solicitacaoTrocaSenhaUsuario.getNovaSenha(), false);
            solicitacao.setConsumida(true);

            solicitacaoGateway.consumirSolicitacao(SolicitacaoMapper.toDto(solicitacao));
            usuarioGateway.saveUsuario(UsuarioMapper.toDto(usuario));

            Notificacao notificacao = NotificacaoMapper.toEntidade(usuario.getEmail(), ASSUNTO_NOTIFICACAO, MENSAGEM_NOTIFICACAO);
            notificacaoGateway.enviarNotificacao(NotificacaoMapper.toDto(notificacao));

            return usuario;
        }

        throw new BadArgumentException("Código inválido.");
    }
}
