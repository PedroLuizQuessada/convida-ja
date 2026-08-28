package com.example.convidaja.infrastructure.rotinas.springscheduling.jobs;

import com.example.convidaja.controllers.SolicitacaoController;
import com.example.convidaja.datasources.NotificacaoDataSource;
import com.example.convidaja.datasources.SolicitacaoDataSource;
import com.example.convidaja.datasources.UsuarioDataSource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Profile("springscheduling")
public class ApagarSolicitacoesVencidasJob {

    private final SolicitacaoController solicitacaoController;

    public ApagarSolicitacoesVencidasJob(SolicitacaoDataSource solicitacaoDataSource, UsuarioDataSource usuarioDataSource, NotificacaoDataSource notificacaoDataSource) {
        this.solicitacaoController = new SolicitacaoController(solicitacaoDataSource, usuarioDataSource, notificacaoDataSource);
    }

    @Scheduled(cron = "0 0 9 ? * MON", zone = "America/Sao_Paulo")
    public void apagarSolicitacoesVencidas() {
        log.info("Apagando solicitações vencidas");
        solicitacaoController.apagarSolicitacoesVencidas();
        log.info("Solicitações vencidas apagadas");
    }

}
