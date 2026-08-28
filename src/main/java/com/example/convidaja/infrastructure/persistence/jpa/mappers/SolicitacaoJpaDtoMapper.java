package com.example.convidaja.infrastructure.persistence.jpa.mappers;

import com.example.convidaja.dtos.SolicitacaoDto;
import com.example.convidaja.infrastructure.persistence.jpa.models.SolicitacaoJpa;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("jpa")
public class SolicitacaoJpaDtoMapper {

    public SolicitacaoJpa toJpa(SolicitacaoDto solicitacaoDto) {
        return new SolicitacaoJpa(solicitacaoDto.id(), solicitacaoDto.email(), solicitacaoDto.codigo(),
                solicitacaoDto.validade(), solicitacaoDto.consumida());
    }

    public SolicitacaoDto toDto(SolicitacaoJpa solicitacaoJpa) {
        return new SolicitacaoDto(solicitacaoJpa.getId(), solicitacaoJpa.getEmail(), solicitacaoJpa.getCodigo(),
                solicitacaoJpa.getValidade(), solicitacaoJpa.getConsumida());
    }
}
