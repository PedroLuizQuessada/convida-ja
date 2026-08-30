package com.example.convidaja.gateways;

import com.example.convidaja.datasources.EventoDataSource;
import com.example.convidaja.dtos.EventoDto;
import com.example.convidaja.dtos.responses.EventoPageResponse;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.entidades.Evento;
import com.example.convidaja.enums.CampoOrdenacaoEventoEnum;
import com.example.convidaja.exceptions.NaoEncontradoException;
import com.example.convidaja.mappers.EventoMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class EventoGateway {

    private final EventoDataSource eventoDataSource;

    public EventoGateway(EventoDataSource eventoDataSource) {
        this.eventoDataSource = eventoDataSource;
    }

    public Evento saveEvento(EventoDto eventoDto) {
        EventoDto eventoSalvo = eventoDataSource.saveEvento(eventoDto);
        return EventoMapper.toEntidade(eventoSalvo);
    }

    public Evento getEventoById(Long id) {
        Optional<EventoDto> eventoDto = eventoDataSource.getEventoById(id);
        if (eventoDto.isEmpty())
            throw new NaoEncontradoException(String.format("Evento %d não encontrado.", id));
        return EventoMapper.toEntidade(eventoDto.get());
    }

    public void deleteEventoById(Long id) {
        eventoDataSource.deleteEventoById(id);
    }

    public EventoPageResponse getEventos(Integer page, Integer size, String nome, LocalDate dataInicio, LocalDate dataFim, String endereco, CampoOrdenacaoEventoEnum campoOrdenacao, Boolean ord) {
        return eventoDataSource.getEventos(page, size, nome, dataInicio, dataFim, endereco, campoOrdenacao, ord);
    }

    public List<EventoResponse> getEventosByDate(LocalDateTime inicio, LocalDateTime fim) {
        return eventoDataSource.getEventosByDate(inicio, fim);
    }
}
