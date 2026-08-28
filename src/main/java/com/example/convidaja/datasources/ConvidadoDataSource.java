package com.example.convidaja.datasources;

import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.dtos.responses.ConvidadoPageResponse;
import com.example.convidaja.enums.CampoOrdenacaoConvidadoEnum;

import java.time.LocalDate;
import java.util.Optional;

public interface ConvidadoDataSource {
    ConvidadoDto saveConvidado(ConvidadoDto convidadoDto);
    void deleteConvidadoById(Long id);
    ConvidadoPageResponse getConvidados(Integer page, Integer size, Long evento, String nome, String email, Boolean confirmado, LocalDate dataResposta, CampoOrdenacaoConvidadoEnum campoOrdenacao, Boolean ord);
    Long countByEventoIdAndEmail(Long eventoId, String email);
    Long countByEventoId(Long eventoId);
    Optional<ConvidadoDto> getConvidadoById(Long id);
    Optional<ConvidadoDto> getConvidadoByIdAndEmail(Long id, String email);
}
