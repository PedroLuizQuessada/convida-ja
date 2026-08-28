package com.example.convidaja.dtos.responses;

import com.example.convidaja.dtos.responses.abstracts.PageResponse;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import java.util.List;

public class UsuarioPageResponse extends PageResponse<UsuarioResponse> {
    @JsonCreator(
            mode = Mode.PROPERTIES
    )
    public UsuarioPageResponse(@JsonProperty("content") List<UsuarioResponse> content,
                               @JsonProperty("totalElements") Long totalElements,
                               @JsonProperty("totalPages") Long totalPages,
                               @JsonProperty("page") Integer page,
                               @JsonProperty("size") Integer size) {
        super(content, totalElements, totalPages, page, size);
    }
}
