package com.tarea.tiendaonline.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "El nombre del producto es requerido")
    private String nombre;

    @Column(nullable = false, precision = 10, scale = 2)
    @NotNull
    @Positive(message = "El precio debe ser positivo")
    private BigDecimal precio;

    @Column(nullable = false)
    @NotNull
    @PositiveOrZero(message = "El stock no puede ser negativo")
    private Integer stock;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "producto_categoria",
            joinColumns = @JoinColumn(name = "producto_id"),
            inverseJoinColumns = @JoinColumn(name = "categoria_id")
    )
    private Set<Categoria> categorias = new HashSet<>();

    public Producto() {}

    public Producto(String nombre, BigDecimal precio, Integer stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public void asignarCategoria(Categoria categoria) {
        categorias.add(categoria);
        categoria.getProductos().add(this);
    }

    public void quitarCategoria(Categoria categoria) {
        categorias.remove(categoria);
        categoria.getProductos().remove(this);
    }

    public boolean verificarStock(Integer cantidadRequerida) {
        return stock >= cantidadRequerida;
    }

    public void descontarStock(Integer cantidad) {
        if (!verificarStock(cantidad)) {
            throw new IllegalArgumentException("Stock insuficiente. Disponible: " + stock + ", requerido: " + cantidad);
        }
        this.stock -= cantidad;
    }

    public void incrementarStock(Integer cantidad) {
        this.stock += cantidad;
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

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Set<Categoria> getCategorias() {
        return categorias;
    }

    public void setCategorias(Set<Categoria> categorias) {
        this.categorias = categorias;
    }
}