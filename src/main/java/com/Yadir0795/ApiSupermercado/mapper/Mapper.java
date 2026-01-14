package com.Yadir0795.ApiSupermercado.mapper;

import com.Yadir0795.ApiSupermercado.dto.DetalleVentaDTO;
import com.Yadir0795.ApiSupermercado.dto.ProductoDTO;
import com.Yadir0795.ApiSupermercado.dto.SucursalDTO;
import com.Yadir0795.ApiSupermercado.dto.VentaDTO;
import com.Yadir0795.ApiSupermercado.model.Producto;
import com.Yadir0795.ApiSupermercado.model.Sucursal;
import com.Yadir0795.ApiSupermercado.model.Venta;


public class Mapper {

    //Mapeo de Producto a ProductoDTO
    public static ProductoDTO toDTO(Producto p){
        if (p==null) return null;

        return ProductoDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .cantidad(p.getCantidad())
                .build();

    }

    //Mapeo de Sucursal a SucursalDTO
    public static SucursalDTO toDTO(Sucursal s){
        if (s==null) return null;

        return SucursalDTO.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();
    }

    //Mapeo de Venta a VentaDTO

    public static VentaDTO toDTO(Venta v){
        if (v==null) return null;

        var detalle = v.getDetalle().stream().map(det->
                DetalleVentaDTO.builder()
                        .id(det.getId())
                        .nombreProd(det.getProducto().getNombre())
                        .cantProd(det.getCantProd())
                        .precio(det.getPrecio())
                        .subTotal(det.getPrecio()* det.getCantProd())
                        .build()
        ).toList();

        var total = detalle.stream()
                .map(DetalleVentaDTO::subTotal)
                .reduce(0.0, Double::sum);

        return VentaDTO.builder()
                .id(v.getId())
                .fecha(v.getFecha())
                .idSucursal(v.getSucursal().getId())
                .estado(v.getEstado())
                .detalle(detalle)
                .total(total)
                .build();
    }
}
