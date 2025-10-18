package com.tarea.tiendaonline.repository;

import com.tarea.tiendaonline.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByEmail(String email);

    boolean existsByEmail(String email);

    @EntityGraph(attributePaths = {"direccion"})
    List<Cliente> findAll();

    @EntityGraph(attributePaths = {"direccion"})
    Optional<Cliente> findById(Long id);
}