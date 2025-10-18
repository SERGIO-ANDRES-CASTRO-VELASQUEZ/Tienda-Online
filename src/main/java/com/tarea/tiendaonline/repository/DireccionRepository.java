package com.tarea.tiendaonline.repository;

import com.tarea.tiendaonline.entity.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface DireccionRepository extends JpaRepository<Direccion, Long> {

    Optional<Direccion> findByClienteId(Long clienteId);
}