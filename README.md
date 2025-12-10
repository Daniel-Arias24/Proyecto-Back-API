# 📦 Backend - API

API REST desarrollada en **Spring Boot**, encargada de gestionar las diferentes entidades del sistema mediante operaciones CRUD (Crear, Leer, Actualizar, Borrar).  
Este backend administra usuarios, clientes, empleados, productos y pedidos dentro de un entorno de comercio electrónico.

---

## 🚀 Características principales

✔️ API REST completa  
✔️ CRUD para todas las tablas  
✔️ Arquitectura en capas (Controladores → Servicios → Repositorios)  
✔️ Uso de DTOs y Mappers  
✔️ Documentación con Swagger (OpenAPI)  
✔️ Base de datos **H2** en memoria  
✔️ Respuestas consistentes con `ResponseEntity`  
✔️ Ideal para pruebas, estudios y prototipado

---

## 🗄️ Base de Datos – H2

Este proyecto utiliza **H2 Database**, una base de datos ligera en memoria, perfecta para entornos de desarrollo.

### 🔧 Configuración usada (`application.properties`)

```properties  
spring.application.name=EcommerceUribe

spring.datasource.url=jdbc:h2:mem:uribed
spring.datasource.username=root
spring.datasource.password=Daniel
spring.jpa.hibernate.ddl-auto=create

springdoc.swagger-ui.path=/docs
springdoc.api-docs-path=/api.docs
```

▶️ Acceso a la consola H2

Una vez ejecutado el proyecto:

🔗 http://localhost:8080/h2-console

Configuración para conectarse:

JDBC URL: jdbc:h2:mem:uribed
username=root
password=Daniel

📁 Estructura del Proyecto
src/main/java/com/example/EcommerceUribe
│
├── ayudas/                 #Enums
├── controladores/          # Controladores (Usuario, Cliente, Empleado, Producto, Pedido)
├── modelos/
│   ├── DTOS/               # Clases DTO
│   ├── mapas/              # Mappers para transformación de datos
│   ├── Cliente.java
│   ├── Empleado.java
│   ├── Pedido.java
│   ├── Producto.java
│   └── Usuario.java
├── repositorios/           # Interfaces JPA
└── Servicios/              # Lógica de negocio

📌 Endpoints principales
Entidad	Endpoint base
👤 Usuario	/api/usuarios
🧑 Cliente	/api/clientes
🧑‍💼 Empleado	/api/empleados
🛒 Producto	/api/productos
🧾 Pedido	/api/pedidos

Cada uno incluye:

✔️ POST — Crear
✔️ GET — Listar
✔️ GET /{id} — Buscar por ID
✔️ PUT /{id} — Actualizar
✔️ DELETE /{id} — Eliminar

📚 Documentación Swagger

La documentación de la API está disponible en:

🔗 http://localhost:8080/swagger-ui/index.html#/

Desde allí puedes probar todos los endpoints.


👨‍💻 Autor

Proyecto desarrollado con fines educativos y prácticos para el aprendizaje de Spring Boot, APIs REST y H2.
