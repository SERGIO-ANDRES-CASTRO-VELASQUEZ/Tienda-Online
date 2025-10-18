package com.tarea.tiendaonline.DTO;

public class ClienteDTO {

    private Long id;
    private String nombre;
    private String email;
    private DireccionDTO direccion;

    public ClienteDTO() {}

    public ClienteDTO(Long id, String nombre, String email, DireccionDTO direccion) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public DireccionDTO getDireccion() {
        return direccion;
    }

    public void setDireccion(DireccionDTO direccion) {
        this.direccion = direccion;
    }
}