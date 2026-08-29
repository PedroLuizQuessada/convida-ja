package com.example.convidaja.dtos;

import java.io.ByteArrayInputStream;

public record ArquivoDto(ByteArrayInputStream file, String extensao) {
}
