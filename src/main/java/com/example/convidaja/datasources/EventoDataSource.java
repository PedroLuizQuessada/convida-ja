package com.example.convidaja.datasources;

import com.example.convidaja.dtos.EventoDto;
import com.example.convidaja.dtos.responses.EventoPageResponse;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.enums.CampoOrdenacaoEventoEnum;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface EventoDataSource {
    EventoDto saveEvento(EventoDto eventoDto);
    Optional<EventoDto> getEventoById(Long id);
    void deleteEventoById(Long id);
    EventoPageResponse getEventos(Integer page, Integer size, String nome, LocalDate dataInicio, LocalDate dataFim, String endereco, CampoOrdenacaoEventoEnum campoOrdenacao, Boolean ord);
    List<EventoResponse> getEventosByDate(LocalDateTime inicio, LocalDateTime fim);
}
