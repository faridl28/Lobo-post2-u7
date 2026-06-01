package com.universidad.apiproductos.controller;

import com.universidad.apiproductos.model.Producto;
import com.universidad.apiproductos.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de productos.
 *
 * Diferencias clave vs @Controller (Post-Contenido 1):
 * - @RestController = @Controller + @ResponseBody: devuelve JSON, no vistas HTML.
 * - ResponseEntity permite controlar el código HTTP de cada respuesta.
 * - @RequestBody deserializa el JSON del body en un objeto Producto (usando Jackson).
 */
@RestController
@RequestMapping("/api/productos")
public class ProductoApiController {

    @Autowired
    private ProductoService servicio;

    /**
     * GET /api/productos
     * Retorna la lista completa de productos.
     * Código HTTP: 200 OK
     */
    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(servicio.obtenerTodos());
    }

    /**
     * GET /api/productos/{id}
     * Retorna el producto con el ID indicado.
     * Código HTTP: 200 OK si existe, 404 Not Found si no existe.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscar(@PathVariable Long id) {
        return servicio.buscarPorId(id)
                .map(ResponseEntity::ok)                    // 200 OK + cuerpo
                .orElse(ResponseEntity.notFound().build()); // 404 sin cuerpo
    }

    /**
     * POST /api/productos
     * Crea un nuevo producto con los datos del body JSON.
     * Código HTTP: 201 Created + objeto creado con ID asignado.
     */
    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto producto) {
        Producto nuevo = servicio.guardar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    /**
     * PUT /api/productos/{id}
     * Reemplaza los datos del producto existente.
     * Código HTTP: 200 OK si existe, 404 Not Found si no existe.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(
            @PathVariable Long id,
            @RequestBody Producto producto) {
        return servicio.buscarPorId(id)
                .map(existente -> {
                    producto.setId(id); // garantiza que el ID no cambie
                    return ResponseEntity.ok(servicio.guardar(producto));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * DELETE /api/productos/{id}
     * Elimina el producto con el ID indicado.
     * Código HTTP: 204 No Content si se eliminó, 404 Not Found si no existe.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (servicio.buscarPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build(); // 404
        }
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();   // 204
    }
}
