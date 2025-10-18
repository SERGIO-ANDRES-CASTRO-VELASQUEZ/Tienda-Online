package com.tarea.tiendaonline.service;

import com.tarea.tiendaonline.entity.Cliente;
import com.tarea.tiendaonline.entity.ItemPedido;
import com.tarea.tiendaonline.entity.Pedido;
import com.tarea.tiendaonline.entity.Producto;
import com.tarea.tiendaonline.entity.ENUMS.EstadoPedido;
import com.tarea.tiendaonline.repository.ClienteRepository;
import com.tarea.tiendaonline.repository.ItemPedidoRepository;
import com.tarea.tiendaonline.repository.PedidoRepository;
import com.tarea.tiendaonline.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    @Transactional
    public Pedido crearPedido(Long clienteId, Map<Long, Integer> productosConCantidad) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado con id: " + clienteId));

        Pedido pedido = new Pedido(cliente);

        for (Map.Entry<Long, Integer> entrada : productosConCantidad.entrySet()) {
            Long productoId = entrada.getKey();
            Integer cantidad = entrada.getValue();

            Producto producto = productoRepository.findById(productoId)
                    .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado con id: " + productoId));

            if (itemPedidoRepository.findByPedidoIdAndProductoId(pedido.getId(), productoId).isPresent()) {
                throw new IllegalArgumentException("El producto ya está en el pedido");
            }

            if (!producto.verificarStock(cantidad)) {
                throw new IllegalArgumentException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            ItemPedido item = new ItemPedido(pedido, producto, cantidad);
            pedido.agregarItem(item);

            producto.descontarStock(cantidad);
            productoRepository.save(producto);
        }

        pedido.recalcularTotal();
        return pedidoRepository.save(pedido);
    }

    @Transactional(readOnly = true)
    public Pedido obtenerPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado con id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Pedido> obtenerTodos() {
        return pedidoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Pedido> obtenerPorCliente(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId);
    }

    @Transactional(readOnly = true)
    public BigDecimal calcularTotalPorCliente(Long clienteId) {
        BigDecimal total = pedidoRepository.calcularTotalPorCliente(clienteId);
        return total != null ? total : BigDecimal.ZERO;
    }

    @Transactional
    public Pedido cambiarEstado(Long id, EstadoPedido nuevoEstado) {
        Pedido pedido = obtenerPorId(id);
        EstadoPedido estadoAnterior = pedido.getEstado();

        if (nuevoEstado == EstadoPedido.CANCELADO && !pedido.sePuedeCancelar()) {
            throw new IllegalArgumentException("El pedido no se puede cancelar en estado: " + estadoAnterior);
        }

        if (nuevoEstado == EstadoPedido.CANCELADO && estadoAnterior != EstadoPedido.CANCELADO) {
            revertirStock(pedido);
        }

        pedido.setEstado(nuevoEstado);
        return pedidoRepository.save(pedido);
    }

    @Transactional
    public void eliminarPedido(Long id) {
        Pedido pedido = obtenerPorId(id);

        if (pedido.getEstado() == EstadoPedido.NUEVO) {
            revertirStock(pedido);
        }

        pedidoRepository.deleteById(id);
    }

    private void revertirStock(Pedido pedido) {
        for (ItemPedido item : pedido.getItems()) {
            Producto producto = item.getProducto();
            producto.incrementarStock(item.getCantidad());
            productoRepository.save(producto);
        }
    }
}