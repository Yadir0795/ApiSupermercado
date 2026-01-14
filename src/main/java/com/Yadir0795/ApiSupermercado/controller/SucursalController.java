package com.Yadir0795.ApiSupermercado.controller;

import com.Yadir0795.ApiSupermercado.dto.SucursalDTO;
import com.Yadir0795.ApiSupermercado.service.ISucursalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

    @Autowired
    private ISucursalService sucursalService;

    @GetMapping
    public ResponseEntity<List<SucursalDTO>> traerSucursales(){

        return ResponseEntity.ok(sucursalService.traerSucursales());
    }

    @PostMapping
    public ResponseEntity<SucursalDTO> crearSucursal(@RequestBody SucursalDTO dto){
        SucursalDTO crear = sucursalService.crearSucursal(dto);

        return ResponseEntity.created(URI.create("/api/sucursales/" + crear.id()))
                .body(crear);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SucursalDTO> actualizar (@PathVariable Long id,
                                                   @RequestBody SucursalDTO dto){
        return ResponseEntity.ok(sucursalService.actualizarSucursal(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarSucursal(@PathVariable Long id){
        sucursalService.eliminarSucursal(id);
        return ResponseEntity.noContent().build();
    }
}
