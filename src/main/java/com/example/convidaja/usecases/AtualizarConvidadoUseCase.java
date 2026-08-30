package com.example.convidaja.usecases;

import com.example.convidaja.dtos.requests.AtualizarConvidadoRequest;
import com.example.convidaja.entidades.Convidado;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.gateways.ConvidadoGateway;
import com.example.convidaja.mappers.ConvidadoMapper;

public class AtualizarConvidadoUseCase {
    private final ConvidadoGateway convidadoGateway;

    public AtualizarConvidadoUseCase(ConvidadoGateway convidadoGateway) {
        this.convidadoGateway = convidadoGateway;
    }

    public Convidado executar(Long id, AtualizarConvidadoRequest atualizarConvidadoRequest) {
        Convidado convidado = convidadoGateway.getConvidadoById(id);
        String mensagemErro = "";

        try {
            convidado.setNome(atualizarConvidadoRequest.nome());
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        try {
            convidado.setEmail(atualizarConvidadoRequest.email());
        }
        catch (RuntimeException e) {
            mensagemErro = mensagemErro + " " + e.getMessage();
        }

        if (atualizarConvidadoRequest.confirmado())
            convidado.aceitarConvite();
        else
            convidado.recusarConvite();

        if (!mensagemErro.isEmpty())
            throw new BadArgumentException(mensagemErro);

        return convidadoGateway.saveConvidado(ConvidadoMapper.toDto(convidado));
    }
}
