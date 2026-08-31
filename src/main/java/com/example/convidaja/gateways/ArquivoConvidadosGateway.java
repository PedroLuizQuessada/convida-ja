package com.example.convidaja.gateways;

import com.example.convidaja.datasources.ArquivoConvidadosDataSource;
import com.example.convidaja.dtos.AdicionarConvidadoDto;
import com.example.convidaja.dtos.ArquivoDto;
import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.dtos.ConvidadoInvalidoDto;

import java.io.ByteArrayInputStream;
import java.util.List;

public class ArquivoConvidadosGateway {
    private final ArquivoConvidadosDataSource arquivoConvidadosDataSource;

    public ArquivoConvidadosGateway(ArquivoConvidadosDataSource arquivoConvidadosDataSource) {
        this.arquivoConvidadosDataSource = arquivoConvidadosDataSource;
    }

    public ArquivoDto gerarArquivo(List<ConvidadoDto> convidadoDtos) {
        return arquivoConvidadosDataSource.gerarArquivo(convidadoDtos);
    }

    public ArquivoDto gerarArquivoConvidadosInvalidos(List<ConvidadoInvalidoDto> convidadoInvalidoDtoList) {
        return arquivoConvidadosDataSource.gerarArquivoConvidadosInvalidos(convidadoInvalidoDtoList);
    }

    public String getArquivoConvidadosExtensao() {
        return arquivoConvidadosDataSource.getArquivoConvidadosExtensao();
    }

    public String getArquivoConvidadosFormato() {
        return arquivoConvidadosDataSource.getArquivoConvidadosFormato();
    }

    public List<AdicionarConvidadoDto> getConvidados(Long evento, ByteArrayInputStream file) {
        return arquivoConvidadosDataSource.getConvidados(evento, file);
    }
}
