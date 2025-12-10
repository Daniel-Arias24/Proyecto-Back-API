package com.example.EcommerceUribe.controladores;

import com.example.EcommerceUribe.modelos.Cliente;
import com.example.EcommerceUribe.modelos.DTOS.ClienteDTO;
import com.example.EcommerceUribe.Servicios.ClienteServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@Tag(name="Controlador para operaciones en la tabla clientes")
public class ClienteControlador {

    //1. Llamar al servicio
    @Autowired
    ClienteServicio servicio;

    //2. Listar los posibles llamados a los servicios disponibles
    //3. se crean funciones por cada posible llamado y se les agrega
    //el metodo HTTP correspondiente (GET/PUT/POST/DELETE)

    //guardar
    @Operation(summary = "Crear un cliente en la Base de Datos")
    @PostMapping(produces = "application/json")
    public ResponseEntity<ClienteDTO> guardar(@RequestBody Cliente datos){
        ClienteDTO respuesta=this.servicio.guardarCliente(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    //listarTodos
    @Operation(summary = "Listar todos los clientes guardados en la Base de Datos")
    @GetMapping(produces = "application/json")
    public ResponseEntity<List<ClienteDTO>>listar(){
        List<ClienteDTO> respuesta=this.servicio.buscarTodosLosClientes();
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    //buscarPorId
    @Operation(summary = "Buscar un cliente en la Base de Datos")
    @GetMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<ClienteDTO>buscarPorId(@PathVariable Integer id){
        ClienteDTO respuesta=this.servicio.buscarClientePorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    //eliminar
    @Operation(summary = "Eliminar un cliente en la Base de Datos")
    @DeleteMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<Void>eliminar(@PathVariable Integer id){
        this.servicio.eliminarCliente(id);
        return ResponseEntity.noContent().build();
    }

    //modificar
    @Operation(summary = "Modifica ciudad y departamento de un cliente en la Base de Datos")
    @PutMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<ClienteDTO> modificar(@PathVariable Integer id,@RequestBody Cliente datos){
        ClienteDTO respuesta=this.servicio.actualizarCliente(id,datos);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

}
