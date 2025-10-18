package com.tarea.tiendaonline.DTO;

import com.tarea.tiendaonline.entity.ENUMS.EstadoPedido;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class PedidoDTO {

    private Long id;
    private LocalDateTime fecha;
    private EstadoPedido estado;
    private BigDecimal total;
    private Long clienteId;
    private String clienteNombre;
    private List<ItemPedidoDTO> items;

    public PedidoDTO() {}

    public PedidoDTO(Long id, LocalDateTime fecha, EstadoPedido estado, BigDecimal total,
                     Long clienteId, String clienteNombre, List<ItemPedidoDTO> items) {
        this.id = id;
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
        this.clienteId = clienteId;
        this.clienteNombre = clienteNombre;
        this.items = items;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public void setClienteNombre(String clienteNombre) {
        this.clienteNombre = clienteNombre;
    }

    public List<ItemPedidoDTO> getItems() {
        return items;
    }

    public void setItems(List<ItemPedidoDTO> items) {
        this.items = items;
    }
}