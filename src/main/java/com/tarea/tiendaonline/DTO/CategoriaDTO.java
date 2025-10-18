package com.tarea.tiendaonline.DTO;

public class CategoriaDTO {

    private Long id;
    private String nombre;
    private Integer cantidadProductos;

    public CategoriaDTO() {}

    public CategoriaDTO(Long id, String nombre, Integer cantidadProductos) {
        this.id = id;
        this.nombre = nombre;
        this.cantidadProductos = cantidadProductos;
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

    public Integer getCantidadProductos() {
        return cantidadProductos;
    }

    public void setCantidadProductos(Integer cantidadProductos) {
        this.cantidadProductos = cantidadProductos;
    }
}