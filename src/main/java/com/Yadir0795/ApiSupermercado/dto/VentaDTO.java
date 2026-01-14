package com.Yadir0795.ApiSupermercado.dto;

import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record VentaDTO(

        //datos de la venta
        Long id,
        LocalDate fecha,
        String estado,
        Double total,

        //datos de la sucursal
        Long idSucursal,

        //lista de detalles
        List<DetalleVentaDTO> detalle
) {
}
