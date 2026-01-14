package com.Yadir0795.ApiSupermercado.controller;

import com.Yadir0795.ApiSupermercado.dto.ProductoDTO;
import com.Yadir0795.ApiSupermercado.service.IProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/productos")
public class ProductoController {

    @Autowired
    private IProductoService productoService;

    @GetMapping
    public ResponseEntity<List<ProductoDTO>> traerProductos (){

        return ResponseEntity.ok(productoService.traerProducto());
    }

    @PostMapping
    public ResponseEntity<ProductoDTO> crearProducto (@RequestBody ProductoDTO productoDTO){
        ProductoDTO creado = productoService.crearProducto(productoDTO);

        return ResponseEntity.created(URI.create("api/productos" + creado.id())).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizarProducto (@PathVariable Long id,
                                                           @RequestBody ProductoDTO productoDTO){
        return ResponseEntity.ok(productoService.actualizarProducto(id, productoDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarProducto (@PathVariable Long id){

        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

}
