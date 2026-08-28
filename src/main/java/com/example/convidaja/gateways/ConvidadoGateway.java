package com.example.convidaja.gateways;

import com.example.convidaja.datasources.ConvidadoDataSource;
import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.dtos.responses.ConvidadoPageResponse;
import com.example.convidaja.entidades.Convidado;
import com.example.convidaja.enums.CampoOrdenacaoConvidadoEnum;
import com.example.convidaja.exceptions.NaoEncontradoException;
import com.example.convidaja.mappers.ConvidadoMapper;

import java.time.LocalDate;
import java.util.Optional;

public class ConvidadoGateway {

    private final ConvidadoDataSource convidadoDataSource;

    public ConvidadoGateway(ConvidadoDataSource convidadoDataSource) {
        this.convidadoDataSource = convidadoDataSource;
    }

    public Convidado saveConvidado(ConvidadoDto convidadoDto) {
        ConvidadoDto convidadoSalvo = convidadoDataSource.saveConvidado(convidadoDto);
        return ConvidadoMapper.toEntidade(convidadoSalvo);
    }

    public void deleteConvidadoById(Long id) {
        convidadoDataSource.deleteConvidadoById(id);
    }

    public ConvidadoPageResponse getConvidados(Integer page, Integer size, Long evento, String nome, String email, Boolean confirmado, LocalDate dataResposta, CampoOrdenacaoConvidadoEnum campoOrdenacao, Boolean ord) {
        return convidadoDataSource.getConvidados(page,  size, evento, nome, email, confirmado, dataResposta, campoOrdenacao, ord);
    }

    public Long countByEventoIdAndEmail(Long eventoId, String email) {
        return convidadoDataSource.countByEventoIdAndEmail(eventoId, email);
    }

    public Long countByEventoId(Long eventoId) {
        return convidadoDataSource.countByEventoId(eventoId);
    }

    public Convidado getConvidadoById(Long id) {
        Optional<ConvidadoDto> convidadoDto = convidadoDataSource.getConvidadoById(id);
        if (convidadoDto.isEmpty())
            throw new NaoEncontradoException(String.format("Convidado %d não encontrado.", id));
        return ConvidadoMapper.toEntidade(convidadoDto.get());
    }

    public Convidado getConvidadoByIdAndEmail(Long id, String email) {
        Optional<ConvidadoDto> convidadoDto = convidadoDataSource.getConvidadoByIdAndEmail(id, email);
        if (convidadoDto.isEmpty())
            throw new NaoEncontradoException(String.format("Convidado %d não encontrado.", id));
        return ConvidadoMapper.toEntidade(convidadoDto.get());
    }
}
