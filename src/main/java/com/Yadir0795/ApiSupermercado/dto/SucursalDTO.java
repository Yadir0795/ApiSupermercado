package com.Yadir0795.ApiSupermercado.dto;

import lombok.Builder;

@Builder
public record SucursalDTO(

        Long id,
        String nombre,
        String direccion

) {
}
