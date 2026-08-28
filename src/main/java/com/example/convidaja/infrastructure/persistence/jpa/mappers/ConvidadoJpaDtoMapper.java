package com.example.convidaja.infrastructure.persistence.jpa.mappers;

import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.dtos.responses.ConvidadoResponse;
import com.example.convidaja.infrastructure.persistence.jpa.models.ConvidadoJpa;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("jpa")
public class ConvidadoJpaDtoMapper {

    public ConvidadoJpa toJpa(ConvidadoDto convidadoDto) {
        return new ConvidadoJpa(convidadoDto.id(), convidadoDto.evento(), convidadoDto.nome(), convidadoDto.email(),
                convidadoDto.confirmado(), convidadoDto.dataResposta());
    }

    public ConvidadoDto toDto(ConvidadoJpa convidadoJpa) {
        return new ConvidadoDto(convidadoJpa.getId(), convidadoJpa.getEvento(), convidadoJpa.getNome(), convidadoJpa.getEmail(),
                convidadoJpa.getConfirmado(), convidadoJpa.getDataResposta());
    }

    public ConvidadoResponse toResponse(ConvidadoJpa convidadoJpa) {
        return new ConvidadoResponse(convidadoJpa.getId(), convidadoJpa.getEvento(), convidadoJpa.getNome(), convidadoJpa.getEmail(),
                convidadoJpa.getConfirmado(), convidadoJpa.getDataResposta());
    }
}
