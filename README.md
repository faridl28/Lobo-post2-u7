# API REST Productos — Spring Boot

API REST CRUD desarrollada con **Spring Boot 3.2** que expone endpoints para gestionar productos usando una colección en memoria como capa de persistencia temporal.  
Utiliza `@RestController` y `ResponseEntity` para devolver JSON con los códigos HTTP correctos en cada operación.

---

## Estructura del proyecto

```
api-productos/
├── src/main/java/com/universidad/apiproductos/
│   ├── ApiProductosApplication.java       # Punto de entrada de Spring Boot
│   ├── model/
│   │   └── Producto.java                  # Entidad: id, nombre, descripcion, precio
│   ├── service/
│   │   └── ProductoService.java           # CRUD en memoria (HashMap singleton)
│   └── controller/
│       ├── ProductoApiController.java     # Endpoints REST con ResponseEntity
│       └── GlobalExceptionHandler.java    # Manejo global de errores JSON
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

---

## Requisitos

| Herramienta | Versión mínima |
|-------------|---------------|
| Java JDK    | 17            |
| Maven       | 3.8+          |
| Postman     | Cualquier versión Desktop |

---

## Cómo ejecutar

```bash
# 1. Clonar el repositorio
git clone https://github.com/faridl28/Lobo-post2-u7.git
cd Lobo-post2-u7

# 2. Ejecutar con Maven
mvn spring-boot:run

# 3. La API queda disponible en
# http://localhost:8081/api/productos
```

---

## Endpoints disponibles

| Método | URL | Código éxito | Código error | Descripción |
|--------|-----|-------------|-------------|-------------|
| GET | `/api/productos` | 200 OK | — | Lista todos los productos |
| GET | `/api/productos/{id}` | 200 OK | 404 Not Found | Busca un producto por ID |
| POST | `/api/productos` | 201 Created | 400 Bad Request | Crea un nuevo producto |
| PUT | `/api/productos/{id}` | 200 OK | 404 Not Found | Actualiza un producto existente |
| DELETE | `/api/productos/{id}` | 204 No Content | 404 Not Found | Elimina un producto |

---

## Ejemplos de uso con Postman

### GET — Listar todos
```
GET http://localhost:8081/api/productos
```
Respuesta `200 OK`:
```json
[
  { "id": 1, "nombre": "Laptop", "descripcion": "Laptop 15 pulgadas 16GB RAM", "precio": 1299.99 },
  { "id": 2, "nombre": "Mouse", "descripcion": "Mouse inalámbrico ergonómico", "precio": 29.99 },
  { "id": 3, "nombre": "Teclado", "descripcion": "Teclado mecánico TKL", "precio": 89.99 }
]
```
<img width="1282" height="700" alt="image" src="https://github.com/user-attachments/assets/0051f6a9-c1e6-4c66-bff5-12adfe049437" />


### POST — Crear producto
```
POST http://localhost:8081/api/productos
Content-Type: application/json
```
Body:
```json
{
  "nombre": "Monitor",
  "descripcion": "Monitor 27 pulgadas 4K",
  "precio": 499.99
}
```
Respuesta `201 Created`:
```json
{ "id": 4, "nombre": "Monitor", "descripcion": "Monitor 27 pulgadas 4K", "precio": 499.99 }
```
<img width="1289" height="717" alt="image" src="https://github.com/user-attachments/assets/4d5d2c06-12b3-4fdb-83fe-ef1a0c3ab797" />


### PUT — Actualizar producto
```
PUT http://localhost:8081/api/productos/4
Content-Type: application/json
```
Body:
```json
{
  "nombre": "Monitor Curvo",
  "descripcion": "Monitor curvo 32 pulgadas QHD",
  "precio": 699.99
}
```
Respuesta `200 OK`:
```json
{ "id": 4, "nombre": "Monitor Curvo", "descripcion": "Monitor curvo 32 pulgadas QHD", "precio": 699.99 }
```
<img width="1286" height="719" alt="image" src="https://github.com/user-attachments/assets/be4a60bc-1e29-483b-992d-2695d1039856" />


### DELETE — Eliminar producto
```
DELETE http://localhost:8081/api/productos/4
```
<img width="1289" height="718" alt="image" src="https://github.com/user-attachments/assets/4473abcc-0b27-4234-8f7f-a7cdedb1131c" />

Respuesta `204 No Content` (sin cuerpo)

### GET — ID inexistente
```
GET http://localhost:8081/api/productos/999
```
Respuesta `404 Not Found`:
```json
{ "error": "Producto no encontrado: 999" }
```
<img width="1282" height="678" alt="image" src="https://github.com/user-attachments/assets/a5f6228d-ca2a-441f-af7f-12494d30c1f7" />


---

## Componentes clave

- **`@RestController`** — combina `@Controller` + `@ResponseBody`: serializa automáticamente los objetos Java a JSON usando Jackson.
- **`ResponseEntity`** — permite controlar el código HTTP, cabeceras y cuerpo de cada respuesta.
- **`@RequestBody`** — deserializa el JSON del body de la petición a un objeto `Producto`.
- **`@PathVariable`** — extrae el `{id}` de la URL.
- **`GlobalExceptionHandler`** — intercepta `RuntimeException` y devuelve un JSON de error en lugar de la página HTML por defecto de Spring Boot.
