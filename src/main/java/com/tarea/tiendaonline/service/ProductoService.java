package com.tarea.tiendaonline.service;

import com.tarea.tiendaonline.entity.Categoria;
import com.tarea.tiendaonline.entity.Producto;
import com.tarea.tiendaonline.repository.CategoriaRepository;
import com.tarea.tiendaonline.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Set;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Transactional
    public Producto crearProducto(Producto producto) {
        if (productoRepository.existsByNombre(producto.getNombre())) {
            throw new IllegalArgumentException("Ya existe un producto con el nombre: " + producto.getNombre());
        }
        return productoRepository.save(producto);
    }

    @Transactional
    public Producto asignarCategorias(Long productoId, Set<String> nombresCategoria) {
        Producto producto = obtenerPorId(productoId);

        for (String nombreCategoria : nombresCategoria) {
            Categoria categoria = categoriaRepository.findByNombre(nombreCategoria)
                    .orElseGet(() -> {
                        Categoria nuevaCategoria = new Categoria(nombreCategoria);
                        return categoriaRepository.save(nuevaCategoria);
                    });
            producto.asignarCategoria(categoria);
        }

        return productoRepository.save(producto);
    }

    @Transactional(readOnly = true)
    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado con id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Producto> obtenerTodos() {
        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Producto> obtenerPorCategoria(String nombreCategoria) {
        return productoRepository.findByCategoriasNombre(nombreCategoria);
    }

    @Transactional(readOnly = true)
    public Page<Producto> obtenerPorCategoriaPaginado(String nombreCategoria, Pageable pageable) {
        return productoRepository.findByCategoriasNombre(nombreCategoria, pageable);
    }

    @Transactional
    public Producto actualizarProducto(Long id, Producto productoActualizado) {
        Producto producto = obtenerPorId(id);

        if (!producto.getNombre().equals(productoActualizado.getNombre()) &&
                productoRepository.existsByNombre(productoActualizado.getNombre())) {
            throw new IllegalArgumentException("Ya existe un producto con el nombre: " + productoActualizado.getNombre());
        }

        producto.setNombre(productoActualizado.getNombre());
        producto.setPrecio(productoActualizado.getPrecio());
        producto.setStock(productoActualizado.getStock());

        return productoRepository.save(producto);
    }

    @Transactional
    public void eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new IllegalArgumentException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }
}