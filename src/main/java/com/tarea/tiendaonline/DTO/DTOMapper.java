package com.tarea.tiendaonline.DTO;

import com.tarea.tiendaonline.entity.*;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class DTOMapper {

    public ClienteDTO toClienteDTO(Cliente cliente) {
        DireccionDTO direccionDTO = null;
        if (cliente.getDireccion() != null) {
            direccionDTO = toDireccionDTO(cliente.getDireccion());
        }
        return new ClienteDTO(
                cliente.getId(),
                cliente.getNombre(),
                cliente.getEmail(),
                direccionDTO
        );
    }

    public DireccionDTO toDireccionDTO(Direccion direccion) {
        return new DireccionDTO(
                direccion.getId(),
                direccion.getCalle(),
                direccion.getCiudad(),
                direccion.getPais(),
                direccion.getZip()
        );
    }

    public ProductoDTO toProductoDTO(Producto producto) {
        Set<String> nombresCategorias = producto.getCategorias().stream()
                .map(Categoria::getNombre)
                .collect(Collectors.toSet());

        return new ProductoDTO(
                producto.getId(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getStock(),
                nombresCategorias
        );
    }

    public CategoriaDTO toCategoriaDTO(Categoria categoria) {
        return new CategoriaDTO(
                categoria.getId(),
                categoria.getNombre(),
                categoria.contarProductos()
        );
    }

    public PedidoDTO toPedidoDTO(Pedido pedido) {
        List<ItemPedidoDTO> itemsDTO = pedido.getItems().stream()
                .map(this::toItemPedidoDTO)
                .collect(Collectors.toList());

        return new PedidoDTO(
                pedido.getId(),
                pedido.getFecha(),
                pedido.getEstado(),
                pedido.getTotal(),
                pedido.getCliente().getId(),
                pedido.getCliente().getNombre(),
                itemsDTO
        );
    }

    public ItemPedidoDTO toItemPedidoDTO(ItemPedido item) {
        return new ItemPedidoDTO(
                item.getId(),
                item.getProducto().getId(),
                item.getProducto().getNombre(),
                item.getCantidad(),
                item.getPrecioUnitario(),
                item.obtenerSubtotal()
        );
    }

    public List<ClienteDTO> toClienteDTOList(List<Cliente> clientes) {
        return clientes.stream()
                .map(this::toClienteDTO)
                .collect(Collectors.toList());
    }

    public List<ProductoDTO> toProductoDTOList(List<Producto> productos) {
        return productos.stream()
                .map(this::toProductoDTO)
                .collect(Collectors.toList());
    }

    public List<CategoriaDTO> toCategoriaDTOList(List<Categoria> categorias) {
        return categorias.stream()
                .map(this::toCategoriaDTO)
                .collect(Collectors.toList());
    }

    public List<PedidoDTO> toPedidoDTOList(List<Pedido> pedidos) {
        return pedidos.stream()
                .map(this::toPedidoDTO)
                .collect(Collectors.toList());
    }
}