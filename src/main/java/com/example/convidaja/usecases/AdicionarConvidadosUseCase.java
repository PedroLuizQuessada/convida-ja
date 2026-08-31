package com.example.convidaja.usecases;

import com.example.convidaja.dtos.AdicionarConvidadoDto;
import com.example.convidaja.dtos.ArquivoDto;
import com.example.convidaja.dtos.ConvidadoDto;
import com.example.convidaja.dtos.ConvidadoInvalidoDto;
import com.example.convidaja.dtos.requests.AdicionarConvidadoRequest;
import com.example.convidaja.exceptions.BadArgumentException;
import com.example.convidaja.gateways.ArquivoConvidadosGateway;
import com.example.convidaja.gateways.ConvidadoGateway;
import com.example.convidaja.gateways.EventoGateway;
import com.example.convidaja.gateways.NotificacaoGateway;
import com.example.convidaja.mappers.ConvidadoMapper;

import java.io.ByteArrayInputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AdicionarConvidadosUseCase {
    private final String conviteUrl;
    private final ArquivoConvidadosGateway arquivoConvidadosGateway;
    private final ConvidadoGateway convidadoGateway;
    private final EventoGateway eventoGateway;
    private final NotificacaoGateway notificacaoGateway;

    public AdicionarConvidadosUseCase(String conviteUrl, ArquivoConvidadosGateway arquivoConvidadosGateway, ConvidadoGateway convidadoGateway, EventoGateway eventoGateway, NotificacaoGateway notificacaoGateway) {
        this.conviteUrl = conviteUrl;
        this.arquivoConvidadosGateway = arquivoConvidadosGateway;
        this.convidadoGateway = convidadoGateway;
        this.eventoGateway = eventoGateway;
        this.notificacaoGateway = notificacaoGateway;
    }

    public ArquivoDto executar(Long evento, ByteArrayInputStream file) {
        List<AdicionarConvidadoDto> convidadosParaAdicionar = arquivoConvidadosGateway.getConvidados(evento, file);
        List<ConvidadoInvalidoDto> convidadosInvalidos = new ArrayList<>();
        AdicionarConvidadoUseCase adicionarConvidadoUseCase = new AdicionarConvidadoUseCase(conviteUrl, convidadoGateway, eventoGateway, notificacaoGateway);

        for (AdicionarConvidadoDto adicionarConvidadoDto : convidadosParaAdicionar) {
            if (adicionarConvidadoDto.convidadoDto().confirmado()) {
                adicionarConvidadoDto = new AdicionarConvidadoDto(
                        new ConvidadoDto(
                                null,
                                adicionarConvidadoDto.convidadoDto().evento(),
                                adicionarConvidadoDto.convidadoDto().nome(),
                                adicionarConvidadoDto.convidadoDto().email(),
                                true,
                                LocalDateTime.now()
                        ),
                        adicionarConvidadoDto.notificar());
            }

            try {
                ConvidadoMapper.toEntidade(adicionarConvidadoDto);
                adicionarConvidadoUseCase.executar(
                        new AdicionarConvidadoRequest(
                                adicionarConvidadoDto.convidadoDto().evento(),
                                adicionarConvidadoDto.convidadoDto().nome(),
                                adicionarConvidadoDto.convidadoDto().email(),
                                adicionarConvidadoDto.convidadoDto().confirmado(),
                                adicionarConvidadoDto.notificar()));
            } catch (BadArgumentException e) {
                convidadosInvalidos.add(new ConvidadoInvalidoDto(adicionarConvidadoDto, adicionarConvidadoDto.notificar(), e.getMessage()));
            }
        }

        if (convidadosInvalidos.isEmpty())
            return null;
        return arquivoConvidadosGateway.gerarArquivoConvidadosInvalidos(convidadosInvalidos);
    }
}
