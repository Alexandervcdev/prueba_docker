package com.todoCodeAcademy.PruebaTecSupermercado.service;

import com.todoCodeAcademy.PruebaTecSupermercado.dto.SucursalDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.model.Sucursal;

import java.util.List;

public interface ISucursalService {

    List<SucursalDTO> traerSucursales();
    SucursalDTO crearSucursal(SucursalDTO sucursalDto);
    SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto);
    void eliminarSucursal(Long id);

}
