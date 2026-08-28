package com.example.convidaja.datasources;

import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.exceptions.GeracaoArquivoException;

import java.io.ByteArrayInputStream;
import java.util.List;

public interface ArquivoConvidadosDataSource {
    ByteArrayInputStream gerarArquivo(List<ConvidadoDto> convidados) throws GeracaoArquivoException;
}
