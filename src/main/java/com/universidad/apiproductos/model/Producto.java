package com.universidad.apiproductos.model;

/**
 * Modelo que representa un Producto en la API REST.
 * Jackson usa los getters/setters para serializar/deserializar JSON
 * automáticamente (no se necesita ninguna anotación extra).
 */
public class Producto {

    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;

    // Constructor vacío requerido por Jackson para deserializar el body JSON
    public Producto() {}

    public Producto(Long id, String nombre, String descripcion, Double precio) {
        this.id          = id;
        this.nombre      = nombre;
        this.descripcion = descripcion;
        this.precio      = precio;
    }

    // --- Getters y Setters ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
}
