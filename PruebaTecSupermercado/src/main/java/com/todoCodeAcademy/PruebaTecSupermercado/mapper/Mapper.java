package com.todoCodeAcademy.PruebaTecSupermercado.mapper;

import com.todoCodeAcademy.PruebaTecSupermercado.dto.DetalleVentaDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.dto.ProductoDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.dto.SucursalDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.dto.VentaDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.model.Producto;
import com.todoCodeAcademy.PruebaTecSupermercado.model.Sucursal;
import com.todoCodeAcademy.PruebaTecSupermercado.model.Venta;

import java.util.stream.Collectors;

public class Mapper {

    //Mapeo de Producto a productoDTO
    public static ProductoDTO toDto(Producto p){
        if (p==null) return null;
        return ProductoDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .cantidad(p.getCantidad())
                .build();
    }

    //Mapeo de Venta a ventaDTO
    public static VentaDTO toDto(Venta venta){
        if (venta==null) return null;
        var detalle = venta.getDetalle().stream().map(det ->
                DetalleVentaDTO.builder()
                        .id(det.getId())
                        .nombreProd(det.getProd().getNombre())
                        .cantProd(det.getCantProducto())
                        .precio(det.getPrecio())
                        .subtotal(det.getPrecio() * det.getCantProducto())
                        .build()
                ).collect(Collectors.toList());

        var total = detalle.stream()
                .map(DetalleVentaDTO::getSubtotal)
                .reduce(0.0, Double::sum);

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .estado(venta.getEstado())
                .idSucursal(venta.getSucursal().getId())
                .detalle(detalle)
                .total(total)
                .build();
    }

    //Mapeo de Sucursal a SucursalDTO
    public static SucursalDTO toDto(Sucursal s){
        if(s==null) return null;
        return SucursalDTO.builder()
                .id(s.getId())
                .nombre(s.getNombre())
                .direccion(s.getDireccion())
                .build();
    }



}
