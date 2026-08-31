package com.example.convidaja.mappers;

import com.example.convidaja.dtos.AdicionarConvidadoDto;
import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.dtos.requests.AdicionarConvidadoRequest;
import com.example.convidaja.dtos.responses.ConvidadoResponse;
import com.example.convidaja.entidades.Convidado;

import java.time.LocalDateTime;

public class ConvidadoMapper {

    private ConvidadoMapper() {}

    public static Convidado toEntidade(AdicionarConvidadoRequest adicionarConvidadoRequest) {
        return new Convidado(null, adicionarConvidadoRequest.evento(), adicionarConvidadoRequest.nome(), adicionarConvidadoRequest.email(), adicionarConvidadoRequest.confirmado(),
                adicionarConvidadoRequest.confirmado() == null ? null : LocalDateTime.now());
    }

    public static Convidado toEntidade(ConvidadoDto convidadoDto) {
        return new Convidado(convidadoDto.id(), convidadoDto.evento(), convidadoDto.nome(), convidadoDto.email(), convidadoDto.confirmado(), convidadoDto.dataResposta());
    }

    public static Convidado toEntidade(AdicionarConvidadoDto adicionarConvidadoDto) {
        return new Convidado(null, adicionarConvidadoDto.convidadoDto().evento(), adicionarConvidadoDto.convidadoDto().nome(), adicionarConvidadoDto.convidadoDto().email(), adicionarConvidadoDto.convidadoDto().confirmado(), adicionarConvidadoDto.convidadoDto().dataResposta());
    }

    public static ConvidadoDto toDto(Convidado convidado) {
        return new ConvidadoDto(convidado.getId(), convidado.getEvento(), convidado.getNome(), convidado.getEmail(), convidado.getConfirmado(), convidado.getDataResposta());
    }

    public static ConvidadoDto toDto(ConvidadoResponse convidadoResponse) {
        return new ConvidadoDto(convidadoResponse.id(), convidadoResponse.evento(), convidadoResponse.nome(), convidadoResponse.email(), convidadoResponse.confirmado(), convidadoResponse.dataResposta());
    }

    public static ConvidadoResponse toResponse(Convidado convidado) {
        return new ConvidadoResponse(convidado.getId(), convidado.getEvento(), convidado.getNome(), convidado.getEmail(), convidado.getConfirmado(), convidado.getDataResposta());
    }

}
