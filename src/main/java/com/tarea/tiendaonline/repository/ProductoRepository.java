package com.tarea.tiendaonline.repository;

import com.tarea.tiendaonline.entity.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findByNombre(String nombre);

    List<Producto> findByCategoriasNombre(String nombreCategoria);

    Page<Producto> findByCategoriasNombre(String nombreCategoria, Pageable pageable);

    @Query("SELECT p FROM Producto p WHERE p.stock < :cantidad")
    List<Producto> findProductosConStockBajo(@Param("cantidad") Integer cantidad);

    boolean existsByNombre(String nombre);
}