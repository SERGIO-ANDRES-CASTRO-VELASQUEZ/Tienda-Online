package com.tarea.tiendaonline.controller;

import com.tarea.tiendaonline.DTO.ClienteDTO;
import com.tarea.tiendaonline.DTO.DTOMapper;
import com.tarea.tiendaonline.entity.Cliente;
import com.tarea.tiendaonline.entity.Direccion;
import com.tarea.tiendaonline.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private DTOMapper dtoMapper;

    @PostMapping
    public ResponseEntity<ClienteDTO> crearCliente(@RequestBody Map<String, Object> request) {
        Cliente cliente = new Cliente();
        cliente.setNombre((String) request.get("nombre"));
        cliente.setEmail((String) request.get("email"));

        Cliente clienteGuardado;
        if (request.containsKey("direccion")) {
            Map<String, String> direccionData = (Map<String, String>) request.get("direccion");
            Direccion direccion = new Direccion(
                    direccionData.get("calle"),
                    direccionData.get("ciudad"),
                    direccionData.get("pais"),
                    direccionData.get("zip")
            );
            clienteGuardado = clienteService.crearClienteConDireccion(cliente, direccion);
        } else {
            clienteGuardado = clienteService.crearCliente(cliente);
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(dtoMapper.toClienteDTO(clienteGuardado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteDTO> obtenerCliente(@PathVariable Long id) {
        Cliente cliente = clienteService.obtenerPorId(id);
        return ResponseEntity.ok(dtoMapper.toClienteDTO(cliente));
    }

    @GetMapping
    public ResponseEntity<List<ClienteDTO>> obtenerTodosLosClientes() {
        List<Cliente> clientes = clienteService.obtenerTodos();
        return ResponseEntity.ok(dtoMapper.toClienteDTOList(clientes));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<ClienteDTO> obtenerPorEmail(@PathVariable String email) {
        Cliente cliente = clienteService.obtenerPorEmail(email);
        return ResponseEntity.ok(dtoMapper.toClienteDTO(cliente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> actualizarCliente(@PathVariable Long id, @RequestBody Cliente cliente) {
        Cliente clienteActualizado = clienteService.actualizarCliente(id, cliente);
        return ResponseEntity.ok(dtoMapper.toClienteDTO(clienteActualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id) {
        clienteService.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }
}