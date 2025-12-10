package com.example.EcommerceUribe.controladores;

import com.example.EcommerceUribe.modelos.DTOS.ProductoDTO;
import com.example.EcommerceUribe.modelos.Producto;
import com.example.EcommerceUribe.Servicios.ProductoServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/productos")
@Tag(name="Controlador para operaciones en la tabla productos")
public class ProductoControlador {

    @Autowired
    ProductoServicio servicio;

    //2. Listar los posibles llamados a los servicios disponibles
    //3. se crean funciones por cada posible llamado y se les agrega
    //el metodo HTTP correspondiente (GET/PUT/POST/DELETE)

    @Operation(summary = "Crear un producto en la Base de Datos")
    @PostMapping(produces = "application/json")
    public ResponseEntity<ProductoDTO> guardar(@RequestBody Producto datos){
        ProductoDTO respuesta=this.servicio.guardarProducto(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    @Operation(summary = "Listar todos los productos guardados en la Base de Datos")
    @GetMapping(produces = "application/json")
    public ResponseEntity<List<ProductoDTO>>listar(){
        List<ProductoDTO> respuesta=this.servicio.buscarTodosLosProductos();
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    @Operation(summary = "Buscar un producto en la Base de Datos")
    @GetMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<ProductoDTO>buscarPorId(@PathVariable Integer id){
        ProductoDTO respuesta=this.servicio.buscarProductoPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    @Operation(summary = "Eliminar un producto en la Base de Datos")
    @DeleteMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<Void>eliminar(@PathVariable Integer id){
        this.servicio.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Modifica marca y nombre de un producto en la Base de Datos")
    @PutMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<ProductoDTO> modificar(@PathVariable Integer id, @RequestBody Producto datos){
        ProductoDTO respuesta=this.servicio.actualizarProducto(id,datos);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

}
