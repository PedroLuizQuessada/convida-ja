package com.example.convidaja.datasources;

import com.example.convidaja.dtos.AdicionarConvidadoDto;
import com.example.convidaja.dtos.ArquivoDto;
import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.dtos.ConvidadoInvalidoDto;
import com.example.convidaja.exceptions.GeracaoArquivoException;

import java.io.ByteArrayInputStream;
import java.util.List;

public interface ArquivoConvidadosDataSource {
    ArquivoDto gerarArquivo(List<ConvidadoDto> convidados) throws GeracaoArquivoException;
    ArquivoDto gerarArquivoConvidadosInvalidos(List<ConvidadoInvalidoDto> convidadoInvalidoDtoList) throws GeracaoArquivoException;
    String getArquivoConvidadosExtensao();
    String getArquivoConvidadosFormato();
    List<AdicionarConvidadoDto> getConvidados(Long evento, ByteArrayInputStream file);
}
