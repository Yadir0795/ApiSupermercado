package com.Yadir0795.ApiSupermercado.service;

import com.Yadir0795.ApiSupermercado.dto.ProductoDTO;
import com.Yadir0795.ApiSupermercado.exception.NotFoundException;
import com.Yadir0795.ApiSupermercado.mapper.Mapper;
import com.Yadir0795.ApiSupermercado.model.Producto;
import com.Yadir0795.ApiSupermercado.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService{

    @Autowired
    private ProductoRepository productoRepository;


    @Override
    public List<ProductoDTO> traerProducto() {
        return productoRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDTO) {
        Producto prod = Producto.builder()
                .nombre(productoDTO.nombre())
                .categoria(productoDTO.categoria())
                .precio(productoDTO.precio())
                .cantidad(productoDTO.cantidad())
                .build();

        return Mapper.toDTO(productoRepository.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO) {

        //Buscar si existe el producto
        Producto prod = productoRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Producto no encontrado"));
        prod.setNombre(productoDTO.nombre());
        prod.setCategoria(productoDTO.categoria());
        prod.setCantidad(productoDTO.cantidad());
        prod.setPrecio(productoDTO.precio());

        return Mapper.toDTO(productoRepository.save(prod));
    }

    @Override
    public void eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)){
            throw new NotFoundException("Producto no encontrado para eliminar");
        }
        productoRepository.deleteById(id);
    }
}
