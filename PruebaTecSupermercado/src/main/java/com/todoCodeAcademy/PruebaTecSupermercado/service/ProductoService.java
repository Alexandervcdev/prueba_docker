package com.todoCodeAcademy.PruebaTecSupermercado.service;

import com.todoCodeAcademy.PruebaTecSupermercado.exception.NotFoundException;
import com.todoCodeAcademy.PruebaTecSupermercado.mapper.Mapper;
import com.todoCodeAcademy.PruebaTecSupermercado.dto.ProductoDTO;
import com.todoCodeAcademy.PruebaTecSupermercado.model.Producto;
import com.todoCodeAcademy.PruebaTecSupermercado.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService implements IProductoService {

    @Autowired
    private ProductoRepository repo;

    @Override
    public List<ProductoDTO> traerProductos() {
        return repo.findAll().stream().map(Mapper::toDto).toList();
    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDto) {
        Producto prod = Producto.builder()
                .nombre(productoDto.getNombre())
                .categoria(productoDto.getCategoria())
                .precio(productoDto.getPrecio())
                .cantidad(productoDto.getCantidad())
                .build();
        return Mapper.toDto(repo.save(prod));
    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDto) {
        //Buscamos si existe el producto en la DB
        Producto prod = repo.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        //si encuentra el producto seteamos los datos
        prod.setNombre(productoDto.getNombre());
        prod.setCategoria(productoDto.getCategoria());
        prod.setCantidad(productoDto.getCantidad());
        prod.setPrecio(productoDto.getPrecio());

        //devolvemos el producto mapeandolo a ProductoDTO
        return Mapper.toDto(repo.save(prod));
    }

    @Override
    public void eliminarProducto(Long id) {
        if(!repo.existsById(id)){
            throw new NotFoundException("Producto no encontrado para su eliminacion");
        }

        repo.deleteById(id);
    }
}
