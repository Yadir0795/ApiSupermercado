package com.Yadir0795.ApiSupermercado.service;

import com.Yadir0795.ApiSupermercado.dto.SucursalDTO;

import java.util.List;

public interface ISucursalService {

    List<SucursalDTO> traerSucursales();
    SucursalDTO crearSucursal(SucursalDTO sucursalDTO);
    SucursalDTO actualizarSucursal (Long id, SucursalDTO sucursalDTO);
    void eliminarSucursal(Long id);
}
