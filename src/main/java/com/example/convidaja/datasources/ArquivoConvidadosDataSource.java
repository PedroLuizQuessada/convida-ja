package com.example.convidaja.datasources;

import com.example.convidaja.dtos.ArquivoDto;
import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.exceptions.GeracaoArquivoException;

import java.util.List;

public interface ArquivoConvidadosDataSource {
    ArquivoDto gerarArquivo(List<ConvidadoDto> convidados) throws GeracaoArquivoException;
}
