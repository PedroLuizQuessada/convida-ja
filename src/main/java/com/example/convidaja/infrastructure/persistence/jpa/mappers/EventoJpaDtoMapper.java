package com.example.convidaja.infrastructure.persistence.jpa.mappers;

import com.example.convidaja.dtos.EventoDto;
import com.example.convidaja.dtos.responses.EventoResponse;
import com.example.convidaja.infrastructure.persistence.jpa.models.EventoJpa;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("jpa")
public class EventoJpaDtoMapper {

    public EventoJpa toJpa(EventoDto eventoDto) {
        return new EventoJpa(eventoDto.id(), eventoDto.nome(), eventoDto.dataInicio(), eventoDto.dataFim(), eventoDto.endereco(), eventoDto.mensagemConvite());
    }

    public EventoDto toDto(EventoJpa eventoJpa) {
        return new EventoDto(eventoJpa.getId(), eventoJpa.getNome(), eventoJpa.getDataInicio(), eventoJpa.getDataFim(), eventoJpa.getEndereco(), eventoJpa.getMensagemConvite());
    }

    public EventoResponse toResponse(EventoJpa eventoJpa) {
        return new EventoResponse(eventoJpa.getId(), eventoJpa.getNome(), eventoJpa.getDataInicio(), eventoJpa.getDataFim(), eventoJpa.getEndereco(), eventoJpa.getMensagemConvite());
    }
}
