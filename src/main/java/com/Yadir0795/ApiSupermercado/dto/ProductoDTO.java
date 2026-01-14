package com.Yadir0795.ApiSupermercado.dto;

import lombok.Builder;

@Builder
public record ProductoDTO(

        Long id,
        String nombre,
        String categoria,
        Double precio,
        int cantidad

) {
}
