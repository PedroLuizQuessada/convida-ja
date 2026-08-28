package com.example.convidaja.usecases;

import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.dtos.responses.ConvidadoPageResponse;
import com.example.convidaja.enums.CampoOrdenacaoConvidadoEnum;
import com.example.convidaja.gateways.ArquivoConvidadosGateway;
import com.example.convidaja.gateways.ConvidadoGateway;
import com.example.convidaja.mappers.ConvidadoMapper;

import java.io.ByteArrayInputStream;
import java.util.List;

public class GerarArquivoConvidadosUseCase {

    private final ConvidadoGateway convidadoGateway;
    private final ArquivoConvidadosGateway arquivoConvidadosGateway;

    public GerarArquivoConvidadosUseCase(ConvidadoGateway convidadoGateway, ArquivoConvidadosGateway arquivoConvidadosGateway) {
        this.convidadoGateway = convidadoGateway;
        this.arquivoConvidadosGateway = arquivoConvidadosGateway;
    }

    public ByteArrayInputStream executar(Long eventoId) {
        Long numConvidados = convidadoGateway.countByEventoId(eventoId);
        ConvidadoPageResponse convidadoPageResponse = convidadoGateway.getConvidados(0, Math.toIntExact(numConvidados), eventoId, null, null, null, null, CampoOrdenacaoConvidadoEnum.NOME, true);
        List<ConvidadoDto> convidadoDtoList = convidadoPageResponse.getContent().stream().map(ConvidadoMapper::toDto).toList();
        return arquivoConvidadosGateway.gerarArquivo(convidadoDtoList);
    }
}
