package com.todoCodeAcademy.PruebaTecSupermercado.service;

import com.todoCodeAcademy.PruebaTecSupermercado.dto.VentaDTO;

import java.util.List;

public interface IVentaService {
    List<VentaDTO> traerVentas();
    VentaDTO crearVenta(VentaDTO ventaDto);
    VentaDTO actualizarVenta(Long id, VentaDTO VentaDto);
    void eliminarVenta(Long id);
}
