package com.tarea.tiendaonline.controller;

import com.tarea.tiendaonline.DTO.DTOMapper;
import com.tarea.tiendaonline.DTO.PedidoDTO;
import com.tarea.tiendaonline.entity.Pedido;
import com.tarea.tiendaonline.entity.ENUMS.EstadoPedido;
import com.tarea.tiendaonline.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private DTOMapper dtoMapper;

    @PostMapping("/cliente/{clienteId}")
    public ResponseEntity<PedidoDTO> crearPedido(
            @PathVariable Long clienteId,
            @RequestBody Map<Long, Integer> productosConCantidad) {
        Pedido pedido = pedidoService.crearPedido(clienteId, productosConCantidad);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(dtoMapper.toPedidoDTO(pedido));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> obtenerPedido(@PathVariable Long id) {
        Pedido pedido = pedidoService.obtenerPorId(id);
        return ResponseEntity.ok(dtoMapper.toPedidoDTO(pedido));
    }

    @GetMapping
    public ResponseEntity<List<PedidoDTO>> obtenerTodosLosPedidos() {
        List<Pedido> pedidos = pedidoService.obtenerTodos();
        return ResponseEntity.ok(dtoMapper.toPedidoDTOList(pedidos));
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<PedidoDTO>> obtenerPedidosPorCliente(@PathVariable Long clienteId) {
        List<Pedido> pedidos = pedidoService.obtenerPorCliente(clienteId);
        return ResponseEntity.ok(dtoMapper.toPedidoDTOList(pedidos));
    }

    @GetMapping("/cliente/{clienteId}/total")
    public ResponseEntity<Map<String, BigDecimal>> obtenerTotalPorCliente(@PathVariable Long clienteId) {
        BigDecimal total = pedidoService.calcularTotalPorCliente(clienteId);
        return ResponseEntity.ok(Map.of("total", total));
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<PedidoDTO> cambiarEstado(
            @PathVariable Long id,
            @RequestParam String valor) {
        EstadoPedido nuevoEstado = EstadoPedido.valueOf(valor.toUpperCase());
        Pedido pedido = pedidoService.cambiarEstado(id, nuevoEstado);
        return ResponseEntity.ok(dtoMapper.toPedidoDTO(pedido));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable Long id) {
        pedidoService.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }
}