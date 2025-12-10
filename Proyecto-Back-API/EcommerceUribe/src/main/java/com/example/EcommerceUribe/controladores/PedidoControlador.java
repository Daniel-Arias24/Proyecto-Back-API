package com.example.EcommerceUribe.controladores;

import com.example.EcommerceUribe.Servicios.PedidoServicio;
import com.example.EcommerceUribe.modelos.DTOS.PedidoDTO;
import com.example.EcommerceUribe.modelos.Pedido;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/pedidos")
@Tag(name="Controlador para operaciones en la tabla pedidos")
public class PedidoControlador {

    //1. Llamar al servicio
    @Autowired
    PedidoServicio servicio;

    //2. Listar los posibles llamados a los servicios disponibles
    //3. se crean funciones por cada posible llamado y se les agrega
    //el metodo HTTP correspondiente (GET/PUT/POST/DELETE)

    //guardar
    @Operation(summary = "Crear un pedido en la Base de Datos")
    @PostMapping(produces = "application/json")
    public ResponseEntity<PedidoDTO> guardar(@RequestBody Pedido datos){
        PedidoDTO respuesta=this.servicio.guardarPedidoGenerico(datos);
        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);
    }

    //listarTodos
    @Operation(summary = "Listar todos los pedidos guardados en la Base de Datos")
    @GetMapping(produces = "application/json")
    public ResponseEntity<List<PedidoDTO>>listar(){
        List<PedidoDTO> respuesta=this.servicio.buscarTodosLosPedidos();
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    //buscarPorId
    @Operation(summary = "Buscar un pedido en la Base de Datos")
    @GetMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<PedidoDTO>buscarPorId(@PathVariable Integer id){
        PedidoDTO respuesta=this.servicio.buscarPedidoPorId(id);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

    //eliminar
    @Operation(summary = "Eliminar un pedido en la Base de Datos")
    @DeleteMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<Void>eliminar(@PathVariable Integer id){
        this.servicio.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }

    //modificar
    @Operation(summary = "Modifica monto total y fecha entrega de un pedido en la Base de Datos")
    @PutMapping(value = "/{id}", produces = "application/json")
    public ResponseEntity<PedidoDTO> modificar(@PathVariable Integer id, @RequestBody Pedido datos){
        PedidoDTO respuesta=this.servicio.actualizarPedido(id,datos);
        return ResponseEntity.status(HttpStatus.OK).body(respuesta);
    }

}
