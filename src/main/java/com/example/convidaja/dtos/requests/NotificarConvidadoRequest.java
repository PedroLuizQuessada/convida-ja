package com.example.convidaja.dtos.requests;

import java.time.LocalDateTime;

public record NotificarConvidadoRequest(Long convidadoId, String convidadoEmail, String mensagem, String eventoNome, LocalDateTime eventoDataInicio, LocalDateTime eventoDataFim, String eventoEndereco) {
}
