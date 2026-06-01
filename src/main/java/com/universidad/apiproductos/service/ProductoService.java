package com.universidad.apiproductos.service;

import com.universidad.apiproductos.model.Producto;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * Servicio que simula la capa de persistencia usando un HashMap en memoria.
 * Al ser @Service, Spring lo gestiona como Singleton: los datos
 * persisten mientras la aplicación esté corriendo.
 */
@Service
public class ProductoService {

    private final Map<Long, Producto> productos = new LinkedHashMap<>();
    private Long contadorId = 1L;

    // Datos de ejemplo al arrancar
    public ProductoService() {
        guardar(new Producto(null, "Laptop",  "Laptop 15 pulgadas 16GB RAM", 1299.99));
        guardar(new Producto(null, "Mouse",   "Mouse inalámbrico ergonómico",   29.99));
        guardar(new Producto(null, "Teclado", "Teclado mecánico TKL",           89.99));
    }

    /** Retorna todos los productos como lista. */
    public List<Producto> obtenerTodos() {
        return new ArrayList<>(productos.values());
    }

    /** Busca por ID; devuelve Optional vacío si no existe. */
    public Optional<Producto> buscarPorId(Long id) {
        return Optional.ofNullable(productos.get(id));
    }

    /**
     * Crea (ID null) o actualiza (ID presente) un producto.
     */
    public Producto guardar(Producto producto) {
        if (producto.getId() == null) {
            producto.setId(contadorId++);
        }
        productos.put(producto.getId(), producto);
        return producto;
    }

    /** Elimina el producto con el ID indicado. */
    public void eliminar(Long id) {
        productos.remove(id);
    }
}
