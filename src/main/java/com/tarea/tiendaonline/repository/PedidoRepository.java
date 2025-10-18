package com.tarea.tiendaonline.repository;

import com.tarea.tiendaonline.entity.Pedido;
import com.tarea.tiendaonline.entity.ENUMS.EstadoPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    @EntityGraph(attributePaths = {"items", "items.producto"})
    Optional<Pedido> findById(Long id);

    @EntityGraph(attributePaths = {"items", "items.producto"})
    List<Pedido> findByClienteId(Long clienteId);

    List<Pedido> findByEstado(EstadoPedido estado);

    @Query("SELECT SUM(p.total) FROM Pedido p WHERE p.cliente.id = :clienteId")
    BigDecimal calcularTotalPorCliente(@Param("clienteId") Long clienteId);

    @Query("SELECT COUNT(p) FROM Pedido p WHERE p.cliente.id = :clienteId AND p.estado = :estado")
    Long contarPorClienteYEstado(@Param("clienteId") Long clienteId, @Param("estado") EstadoPedido estado);
}