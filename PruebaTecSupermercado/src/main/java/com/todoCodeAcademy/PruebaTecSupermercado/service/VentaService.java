package com.todoCodeAcademy.PruebaTecSupermercado.service;

import com.todoCodeAcademy.PruebaTecSupermercado.dto.DetalleVentaDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.dto.VentaDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.exception.NotFoundException;
import com.todoCodeAcademy.PruebaTecSupermercado.mapper.Mapper;
import com.todoCodeAcademy.PruebaTecSupermercado.model.DetalleVenta;
import com.todoCodeAcademy.PruebaTecSupermercado.model.Producto;
import com.todoCodeAcademy.PruebaTecSupermercado.model.Sucursal;
import com.todoCodeAcademy.PruebaTecSupermercado.model.Venta;
import com.todoCodeAcademy.PruebaTecSupermercado.repository.ProductoRepository;
import com.todoCodeAcademy.PruebaTecSupermercado.repository.SucursalRepository;
import com.todoCodeAcademy.PruebaTecSupermercado.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private VentaRepository ventaRepo;
    @Autowired
    private SucursalRepository sucursalRepo;
    @Autowired
    private ProductoRepository productoRepo;

    @Override
    public List<VentaDTO> traerVentas() {
        List<Venta> ventas = ventaRepo.findAll();
        List<VentaDTO> ventasDto = new ArrayList<>();
        VentaDTO dto;
        for (Venta v : ventas){
            dto = Mapper.toDto(v);
            ventasDto.add(dto);
        }
        return ventasDto;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDto) {
        //validaciones
        if(ventaDto == null) throw new RuntimeException("Venta DTO es null");
        if(ventaDto.getIdSucursal()==null) throw new RuntimeException("Debe indicar la sucursal");
        if(ventaDto.getDetalle()==null || ventaDto.getDetalle().isEmpty()) throw new RuntimeException("Debe incluir al menos un producto");

        //buscar la sucursal
        Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal()).orElse(null);
        if (suc == null) throw new NotFoundException("Sucursal no encontrada");

        //crear la venta
        Venta v = new Venta();
        v.setFecha(ventaDto.getFecha());
        v.setEstado(ventaDto.getEstado());
        v.setSucursal(suc);
        v.setTotal(ventaDto.getTotal());


        //la lista de detalles
        // |--> Aca están los productos
        List<DetalleVenta> detalles = new ArrayList<>();
        Double totalCalculado = 0.0;

        for(DetalleVentaDTO detDto : ventaDto.getDetalle()){
            //Buscar producto por id (tu dto usa id como id de producto)
            Producto p = productoRepo.findByNombre(detDto.getNombreProd()).orElse(null);
            if(p==null){
                throw new RuntimeException("Producto no encontrado :" + detDto.getNombreProd());
            }

            //creamos el DetalleVenta
            DetalleVenta detalleVent = new DetalleVenta();
            detalleVent.setProd(p);
            detalleVent.setPrecio(detDto.getPrecio());
            detalleVent.setCantProducto(detDto.getCantProd());
            detalleVent.setVenta(v);

            detalles.add(detalleVent);
            totalCalculado = totalCalculado+(detDto.getPrecio()*detDto.getCantProd());
        }
        //seteamos la lista de detalle venta
        v.setDetalle(detalles);

        //guardamos en la BD
        v = ventaRepo.save(v);

        //mapeo de salida
        VentaDTO ventaSalida = Mapper.toDto(v);
        return ventaSalida;
    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDTO) {
        //Buscar si la venta existe para actualizarla
        Venta venta = ventaRepo.findById(id).orElse(null);

        //validamos los datos
        if (venta==null) throw new RuntimeException("Venta no encontrada");
        if(ventaDTO.getFecha()!=null){
            venta.setFecha(ventaDTO.getFecha());
        }
        if(ventaDTO.getEstado()!=null){
            venta.setEstado(ventaDTO.getEstado());
        }
        if(ventaDTO.getTotal()!=null){
            venta.setTotal(ventaDTO.getTotal());
        }
        if(ventaDTO.getIdSucursal()!=null){
            Sucursal s = sucursalRepo.findById(ventaDTO.getId()).orElse(null);
            if(s == null)throw new NotFoundException("Sucursal no encontrada");
            venta.setSucursal(s);
        }
        ventaRepo.save(venta);
        return Mapper.toDto(venta);
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta venta = ventaRepo.findById(id).orElse(null);
        if (venta==null) throw new RuntimeException("Venta no encontrada");
        ventaRepo.delete(venta);
    }
}
