package com.productos.productos_backend.service;

import com.productos.productos_backend.entity.Producto;
import com.productos.productos_backend.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    public Producto crear(Producto producto) throws Exception {
        if (producto.getTitle() == null || producto.getTitle().isBlank()) {
            throw new Exception("El título es obligatorio");
        }
        if (producto.getPrice() == null || producto.getPrice() <= 0) {
            throw new Exception("El precio debe ser mayor a 0");
        }
        if (producto.getCategory() == null || producto.getCategory().isBlank()) {
            throw new Exception("La categoría es obligatoria");
        }

        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) throws Exception {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new Exception("Producto no encontrado"));

        if (datos.getTitle() != null) {
            producto.setTitle(datos.getTitle());
        }
        if (datos.getPrice() != null) {
            producto.setPrice(datos.getPrice());
        }
        if (datos.getDescription() != null) {
            producto.setDescription(datos.getDescription());
        }
        if (datos.getCategory() != null) {
            producto.setCategory(datos.getCategory());
        }

        return productoRepository.save(producto);
    }

    public void eliminar(Long id) throws Exception {
        if (!productoRepository.existsById(id)) {
            throw new Exception("Producto no encontrado");
        }
        productoRepository.deleteById(id);
    }
}
