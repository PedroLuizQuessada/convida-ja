package com.example.convidaja.gateways;

import com.example.convidaja.datasources.ArquivoConvidadosDataSource;
import com.example.convidaja.dtos.ConvidadoDto;

import java.io.ByteArrayInputStream;
import java.util.List;

public class ArquivoConvidadosGateway {
    private final ArquivoConvidadosDataSource arquivoConvidadosDataSource;

    public ArquivoConvidadosGateway(ArquivoConvidadosDataSource arquivoConvidadosDataSource) {
        this.arquivoConvidadosDataSource = arquivoConvidadosDataSource;
    }

    public ByteArrayInputStream gerarArquivo(List<ConvidadoDto> convidadoDtos) {
        return arquivoConvidadosDataSource.gerarArquivo(convidadoDtos);
    }
}
