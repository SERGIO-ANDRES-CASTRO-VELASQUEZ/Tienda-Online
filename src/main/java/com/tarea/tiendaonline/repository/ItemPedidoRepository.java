package com.tarea.tiendaonline.repository;

import com.tarea.tiendaonline.entity.ItemPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {

    List<ItemPedido> findByPedidoId(Long pedidoId);

    @Query("SELECT i FROM ItemPedido i WHERE i.pedido.id = :pedidoId AND i.producto.id = :productoId")
    Optional<ItemPedido> findByPedidoIdAndProductoId(@Param("pedidoId") Long pedidoId, @Param("productoId") Long productoId);

    List<ItemPedido> findByProductoId(Long productoId);
}