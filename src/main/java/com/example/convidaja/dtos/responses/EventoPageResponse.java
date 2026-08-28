package com.example.convidaja.dtos.responses;

import com.example.convidaja.dtos.responses.abstracts.PageResponse;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class EventoPageResponse extends PageResponse<EventoResponse> {
    @JsonCreator(
            mode = Mode.PROPERTIES
    )
    public EventoPageResponse(@JsonProperty("content") List<EventoResponse> content,
                              @JsonProperty("totalElements") Long totalElements,
                              @JsonProperty("totalPages") Long totalPages,
                              @JsonProperty("page") Integer page,
                              @JsonProperty("size") Integer size) {
        super(content, totalElements, totalPages, page, size);
    }
}
