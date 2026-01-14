package com.Yadir0795.ApiSupermercado.controller;

import com.Yadir0795.ApiSupermercado.dto.VentaDTO;
import com.Yadir0795.ApiSupermercado.service.IVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private IVentaService ventaService;

    @GetMapping
    public ResponseEntity<List<VentaDTO>> traerVentas(){

        return ResponseEntity.ok(ventaService.traerVentas());
    }

    @PostMapping
    public ResponseEntity<VentaDTO> crearVenta(@RequestBody VentaDTO dto){
        VentaDTO crear = ventaService.crearVenta(dto);

        return ResponseEntity.created(URI.create("/api/ventas/" + crear.id()))
                .body(crear);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VentaDTO> actualizarVenta (@PathVariable Long id,
                                                     @RequestBody VentaDTO dto){

        return ResponseEntity.ok(ventaService.actualizarVenta(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarVenta(@PathVariable Long id){
        ventaService.eliminarVenta(id);

        return ResponseEntity.noContent().build();
    }

}
