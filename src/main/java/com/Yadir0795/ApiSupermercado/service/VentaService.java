package com.Yadir0795.ApiSupermercado.service;

import com.Yadir0795.ApiSupermercado.dto.DetalleVentaDTO;
import com.Yadir0795.ApiSupermercado.dto.VentaDTO;
import com.Yadir0795.ApiSupermercado.exception.NotFoundException;
import com.Yadir0795.ApiSupermercado.mapper.Mapper;
import com.Yadir0795.ApiSupermercado.model.DetalleVenta;
import com.Yadir0795.ApiSupermercado.model.Producto;
import com.Yadir0795.ApiSupermercado.model.Sucursal;
import com.Yadir0795.ApiSupermercado.model.Venta;
import com.Yadir0795.ApiSupermercado.repository.ProductoRepository;
import com.Yadir0795.ApiSupermercado.repository.SucursalRepository;
import com.Yadir0795.ApiSupermercado.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private VentaRepository ventaRepository;
    @Autowired
    private ProductoRepository productoRepository;
    @Autowired
    private SucursalRepository sucursalRepository;

    @Override
    public List<VentaDTO> traerVentas() {

        List<Venta> ventas = ventaRepository.findAll();
        List<VentaDTO> ventasDto = new ArrayList<>();
        VentaDTO ventaDTO;

        for (Venta v : ventas){
            ventaDTO = Mapper.toDTO(v);
            ventasDto.add(ventaDTO);
        }

        return ventasDto;

    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDTO) {

        //Validaciones
        if (ventaDTO == null) throw new NotFoundException("VentaDTO es null");
        if (ventaDTO.idSucursal() == null) throw new NotFoundException("Debe indicar la sucursal");
        if (ventaDTO.detalle() == null || ventaDTO.detalle().isEmpty())
            throw new NotFoundException("Debe incluir al menos un productos");

        //Buscar la sucursal
        Sucursal suc = sucursalRepository.findById(ventaDTO.idSucursal()).orElse(null);
        if (suc == null){
            throw new NotFoundException("Sucursal no encontrada");
        }

        //Crear la venta
        Venta venta = new Venta();
        venta.setFecha(ventaDTO.fecha());
        venta.setEstado(ventaDTO.estado());
        venta.setSucursal(suc);
        venta.setTotal(ventaDTO.total());

        //Lista de detalles
        //--> aqui estan los productos
        List<DetalleVenta> detalles = new ArrayList<>();
        Double totalcalculado = 0.0;

        for (DetalleVentaDTO detDTO : ventaDTO.detalle() ){
            Producto p = productoRepository.findByNombre(detDTO.nombreProd()).orElse(null);
            if (p == null)
            {throw new RuntimeException("Producto no encontrado" + detDTO.nombreProd());}

            //Crear detalle
            DetalleVenta detalleVenta =new DetalleVenta();
            detalleVenta.setProducto(p);
            detalleVenta.setPrecio(detDTO.precio());
            detalleVenta.setCantProd(detDTO.cantProd());
            detalleVenta.setVenta(venta);

            detalles.add(detalleVenta);
            totalcalculado = totalcalculado+(detDTO.precio()*detDTO.cantProd());
        }

        //seteamos la lista de detalles venta
        venta.setDetalle(detalles);

        //Guardamos en la BD
        venta = ventaRepository.save(venta);

        //Mapeamos la salida
        return Mapper.toDTO(venta);

    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO) {
        //Buscar si la venta existe para actualizar
        Venta v = ventaRepository.findById(id).orElse(null);
        if (v == null) throw new NotFoundException("Venta no encontrada");

        if (ventaDTO.fecha()!=null){
            v.setFecha(ventaDTO.fecha());
        }
        if (ventaDTO.estado()!=null){
            v.setEstado(ventaDTO.estado());
        }
        if (ventaDTO.total()!=null){
            v.setTotal(ventaDTO.total());
        }
        if (ventaDTO.idSucursal()!=null){
            Sucursal suc = sucursalRepository.findById(ventaDTO.idSucursal()).orElse(null);
            if (suc == null) throw new NotFoundException("Sucursal no encontrada");
            v.setSucursal(suc);
        }

        ventaRepository.save(v);

        return Mapper.toDTO(v);
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta v = ventaRepository.findById(id).orElse(null);
        if (v == null) throw new NotFoundException("Venta no encontrada");
        ventaRepository.delete(v);
    }
}