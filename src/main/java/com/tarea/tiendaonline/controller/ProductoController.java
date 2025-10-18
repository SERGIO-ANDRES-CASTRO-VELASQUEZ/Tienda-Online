package com.tarea.tiendaonline.controller;

import com.tarea.tiendaonline.DTO.DTOMapper;
import com.tarea.tiendaonline.DTO.ProductoDTO;
import com.tarea.tiendaonline.entity.Producto;
import com.tarea.tiendaonline.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private DTOMapper dtoMapper;

    @PostMapping
    public ResponseEntity<ProductoDTO> crearProducto(@RequestBody Producto producto) {
        Producto productoGuardado = productoService.crearProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(dtoMapper.toProductoDTO(productoGuardado));
    }

    @PostMapping("/{id}/categorias")
    public ResponseEntity<ProductoDTO> asignarCategorias(
            @PathVariable Long id,
            @RequestBody Set<String> nombresCategoria) {
        Producto producto = productoService.asignarCategorias(id, nombresCategoria);
        return ResponseEntity.ok(dtoMapper.toProductoDTO(producto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoDTO> obtenerProducto(@PathVariable Long id) {
        Producto producto = productoService.obtenerPorId(id);
        return ResponseEntity.ok(dtoMapper.toProductoDTO(producto));
    }

    @GetMapping
    public ResponseEntity<?> obtenerProductos(
            @RequestParam(required = false) String categoria,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (categoria != null && !categoria.isEmpty()) {
            Page<Producto> productos = productoService.obtenerPorCategoriaPaginado(
                    categoria, PageRequest.of(page, size));
            Page<ProductoDTO> productosDTO = productos.map(dtoMapper::toProductoDTO);
            return ResponseEntity.ok(productosDTO);
        }

        List<Producto> productos = productoService.obtenerTodos();
        return ResponseEntity.ok(dtoMapper.toProductoDTOList(productos));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizarProducto(
            @PathVariable Long id,
            @RequestBody Producto producto) {
        Producto productoActualizado = productoService.actualizarProducto(id, producto);
        return ResponseEntity.ok(dtoMapper.toProductoDTO(productoActualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}