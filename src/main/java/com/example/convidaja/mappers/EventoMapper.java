package com.example.convidaja.mappers;

import com.example.convidaja.dtos.EventoDto;
import com.example.convidaja.dtos.requests.CriarEventoRequest;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.entidades.Evento;

public class EventoMapper {

    private EventoMapper() {}

    public static EventoDto toDto(Evento evento) {
        return new EventoDto(evento.getId(), evento.getNome(), evento.getData(), evento.getEndereco());
    }

    public static Evento toEntidade(CriarEventoRequest criarEventoRequest) {
        return new Evento(null, criarEventoRequest.nome(), criarEventoRequest.data(), criarEventoRequest.endereco());
    }

    public static Evento toEntidade(EventoDto eventoDto) {
        return new Evento(eventoDto.id(), eventoDto.nome(), eventoDto.data(), eventoDto.endereco());
    }

    public static EventoResponse toResponse(Evento evento) {
        return new EventoResponse(evento.getId(), evento.getNome(), evento.getData(), evento.getEndereco());
    }
}
