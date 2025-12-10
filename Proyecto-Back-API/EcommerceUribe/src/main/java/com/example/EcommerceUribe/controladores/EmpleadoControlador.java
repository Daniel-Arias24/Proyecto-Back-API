package com.example.EcommerceUribe.controladores;

import com.example.EcommerceUribe.modelos.DTOS.EmpleadoDTO;
import com.example.EcommerceUribe.modelos.Empleado;
import com.example.EcommerceUribe.Servicios.EmpleadoServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
@Tag(name="Controlador para operaciones en la tabla empleados")
public class EmpleadoControlador {

    //1. Llamar al servicio
    @Autowired
    EmpleadoServicio Servicio;

    //2. Listar los posibles llamados a los servicios disponibles
    //3. se crean funciones por cada posible llamado y se les agrega
    //el metodo HTTP correspondiente (GET/PUT/POST/DELETE)

    //guardar
    @Operation(summary = "Crear un empleado en la Base de Datos")
    @PostMapping(produces = "application/json")
    public ResponseEntity<EmpleadoDTO> guardar(@RequestBody Empleado datos){
        EmpleadoDTO respuesta=this.Servicio.guardarEmpleado(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    //listarTodos
    @Operation(summary = "Listar todos los empleados guardados en la Base de Datos")
    @GetMapping(produces = "application/json")
    public ResponseEntity<List<EmpleadoDTO>>listar(){
        List<EmpleadoDTO> respuesta=this.Servicio.buscarTodosLosEmpleados();
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    //buscarPorId
    @Operation(summary = "Buscar un Empleado en la Base de Datos")
    @GetMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<EmpleadoDTO>buscarPorId(@PathVariable Integer id){
        EmpleadoDTO respuesta=this.Servicio.buscarEmpleadoPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    //eliminar
    @Operation(summary = "Eliminar un empleado en la Base de Datos")
    @DeleteMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<Void>eliminar(@PathVariable Integer id){
        this.Servicio.eliminarEmpleado(id);
        return ResponseEntity.noContent().build();
    }

    //modificar
    @Operation(summary = "Modifica cargo y cede de un empleado en la Base de Datos")
    @PutMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<EmpleadoDTO> modificar(@PathVariable Integer id, @RequestBody Empleado datos){
        EmpleadoDTO respuesta=this.Servicio.actualizarEmpleado(id,datos);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

}
