package com.todoCodeAcademy.PruebaTecSupermercado.controller;

import com.todoCodeAcademy.PruebaTecSupermercado.dto.SucursalDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.dto.VentaDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.service.ISucursalService;
import com.todoCodeAcademy.PruebaTecSupermercado.service.IVentaService;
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
    public ResponseEntity<VentaDTO> crearVenta(@RequestBody VentaDTO ventaDTO){
        VentaDTO creado = ventaService.crearVenta(ventaDTO);
        return ResponseEntity.created(URI.create("api/ventas" + creado.getId())).body(creado);
    }

    @PutMapping("/{id}")
    public VentaDTO actualizarVenta(@PathVariable Long id,
                                                          @RequestBody VentaDTO ventaDTO){
        return ventaService.actualizarVenta(id,ventaDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarVenta (@PathVariable Long id){
        ventaService.eliminarVenta(id);
        return ResponseEntity.noContent().build();
    }
}
