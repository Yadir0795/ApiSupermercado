package com.Yadir0795.ApiSupermercado.service;

import com.Yadir0795.ApiSupermercado.dto.SucursalDTO;
import com.Yadir0795.ApiSupermercado.exception.NotFoundException;
import com.Yadir0795.ApiSupermercado.mapper.Mapper;
import com.Yadir0795.ApiSupermercado.model.Sucursal;
import com.Yadir0795.ApiSupermercado.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalService implements ISucursalService{

    @Autowired
    private SucursalRepository sucursalRepository;

    @Override
    public List<SucursalDTO> traerSucursales() {
        return sucursalRepository.findAll()
                .stream()
                .map(Mapper::toDTO)
                .toList();
    }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursalDTO) {
        Sucursal suc = Sucursal.builder()
                .nombre(sucursalDTO.nombre())
                .direccion(sucursalDTO.direccion())
                .build();
        return Mapper.toDTO(sucursalRepository.save(suc));
    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDTO) {
        Sucursal suc = sucursalRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Sucursal no encontrada"));

        suc.setNombre(sucursalDTO.nombre());
        suc.setDireccion(sucursalDTO.direccion());

        return Mapper.toDTO(sucursalRepository.save(suc));
    }

    @Override
    public void eliminarSucursal(Long id) {
        if (!sucursalRepository.existsById(id))
            throw new NotFoundException("Sucursal no encontrada");

        sucursalRepository.deleteById(id);
    }
}
