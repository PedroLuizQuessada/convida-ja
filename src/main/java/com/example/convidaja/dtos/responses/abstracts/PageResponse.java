package com.example.convidaja.dtos.responses.abstracts;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public abstract class PageResponse<T> {
    private List<T> content;
    private Long totalElements;
    private Long totalPages;
    private Integer number;
    private Integer size;
}
