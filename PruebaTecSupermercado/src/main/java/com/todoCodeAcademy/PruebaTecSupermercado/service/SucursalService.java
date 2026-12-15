package com.todoCodeAcademy.PruebaTecSupermercado.service;

import com.todoCodeAcademy.PruebaTecSupermercado.dto.SucursalDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.exception.NotFoundException;
import com.todoCodeAcademy.PruebaTecSupermercado.mapper.Mapper;
import com.todoCodeAcademy.PruebaTecSupermercado.model.Producto;
import com.todoCodeAcademy.PruebaTecSupermercado.model.Sucursal;
import com.todoCodeAcademy.PruebaTecSupermercado.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SucursalService implements ISucursalService{

    @Autowired
    private SucursalRepository sucu;

    @Override
    public List<SucursalDTO> traerSucursales() {
        return sucu.findAll().stream().map(Mapper::toDto).toList();
    }

    @Override
    public SucursalDTO crearSucursal(SucursalDTO sucursalDto) {
        Sucursal s = Sucursal.builder()
                .nombre(sucursalDto.getNombre())
                .direccion(sucursalDto.getDireccion())
                .build();
        return Mapper.toDto(sucu.save(s));
    }

    @Override
    public SucursalDTO actualizarSucursal(Long id, SucursalDTO sucursalDto) {
        //Buscamos si existe
        Sucursal s = sucu.findById(id).orElseThrow(() -> new NotFoundException("Sucursal no encontrado"));

        //si encuentra la sucursal seteamos los datos
        s.setNombre(sucursalDto.getNombre());
        s.setDireccion(sucursalDto.getDireccion());

        return Mapper.toDto(sucu.save(s));
    }

    @Override
    public void eliminarSucursal(Long id) {
        if(!sucu.existsById(id)){
            throw new NotFoundException("Sucursal no encontrada para su eliminacion");
        }
        sucu.deleteById(id);
    }
}
