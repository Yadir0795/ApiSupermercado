package com.Yadir0795.ApiSupermercado.dto;

import lombok.Builder;

@Builder
public record DetalleVentaDTO(

        Long id,
        String nombreProd,
        Integer cantProd,
        Double precio,
        Double subTotal
) {
}
