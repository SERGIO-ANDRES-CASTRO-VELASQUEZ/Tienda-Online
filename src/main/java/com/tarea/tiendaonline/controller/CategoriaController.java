package com.tarea.tiendaonline.controller;

import com.tarea.tiendaonline.DTO.CategoriaDTO;
import com.tarea.tiendaonline.DTO.DTOMapper;
import com.tarea.tiendaonline.entity.Categoria;
import com.tarea.tiendaonline.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private DTOMapper dtoMapper;

    @PostMapping
    public ResponseEntity<CategoriaDTO> crearCategoria(@RequestBody Categoria categoria) {
        Categoria categoriaGuardada = categoriaService.crearCategoria(categoria);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(dtoMapper.toCategoriaDTO(categoriaGuardada));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> obtenerCategoria(@PathVariable Long id) {
        Categoria categoria = categoriaService.obtenerPorId(id);
        return ResponseEntity.ok(dtoMapper.toCategoriaDTO(categoria));
    }

    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> obtenerTodasLasCategorias() {
        List<Categoria> categorias = categoriaService.obtenerTodas();
        return ResponseEntity.ok(dtoMapper.toCategoriaDTOList(categorias));
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<CategoriaDTO> obtenerPorNombre(@PathVariable String nombre) {
        Categoria categoria = categoriaService.obtenerPorNombre(nombre);
        return ResponseEntity.ok(dtoMapper.toCategoriaDTO(categoria));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> actualizarCategoria(
            @PathVariable Long id,
            @RequestBody Categoria categoria) {
        Categoria categoriaActualizada = categoriaService.actualizarCategoria(id, categoria);
        return ResponseEntity.ok(dtoMapper.toCategoriaDTO(categoriaActualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Long id) {
        categoriaService.eliminarCategoria(id);
        return ResponseEntity.noContent().build();
    }
}