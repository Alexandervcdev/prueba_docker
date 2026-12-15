package com.todoCodeAcademy.PruebaTecSupermercado.repository;

import com.todoCodeAcademy.PruebaTecSupermercado.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductoRepository extends JpaRepository <Producto,Long> {
    //buscar producto por nombre
    Optional<Producto> findByNombre(String nombre);
}
