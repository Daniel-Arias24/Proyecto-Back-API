package com.example.EcommerceUribe.Servicios;

import com.example.EcommerceUribe.modelos.DTOS.EmpleadoDTO;
import com.example.EcommerceUribe.modelos.Empleado;
import com.example.EcommerceUribe.modelos.mapas.IEmpleadoMapa;
import com.example.EcommerceUribe.repositorios.IEmpleadoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoServicio {
    @Autowired
    private IEmpleadoRepositorio repositorio;

    @Autowired
    private IEmpleadoMapa mapa;

    //1. ACTIVADO EL SERVICIO DE GUARDADO DE DATOS
    public EmpleadoDTO guardarEmpleado(Empleado datosEmpleado) {
        //LOGICA DE NEGOCIO

        //Validación de que el costo de envío no sea negativo
        if (datosEmpleado.getSalario() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El salario no puede ser negativo"
            );
        }

        //Intentar guardar el pedido
        Empleado empleadoGuardado = this.repositorio.save(datosEmpleado);
        if (empleadoGuardado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el empleado en la base de datos"
            );
        }
        return this.mapa.convertir_empleado_a_empleadoDTO(empleadoGuardado);
    }

    //Buscar todos usuarios (Lista)
    public List<EmpleadoDTO> buscarTodosLosEmpleados(){
        List<Empleado> listaDeEmpleadosConsultados=this.repositorio.findAll();
        return this.mapa.convertir_lista_a_listadtoempleado(listaDeEmpleadosConsultados);
    }

    //Buscar Un usuario por ID
    public EmpleadoDTO buscarEmpleadoPorId(Integer id){
        Optional<Empleado> empleadoQueEstoyBuscando=this.repositorio.findById(id);
        if(!empleadoQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun empleado con el id "+id+" agregado"
            );
        }
        Empleado empleadoEncontrado = empleadoQueEstoyBuscando.get();
        return this.mapa.convertir_empleado_a_empleadoDTO(empleadoEncontrado);
    }

    //eliminar usuario
    public void eliminarEmpleado(Integer id){
        Optional<Empleado> empleadoQueEstoyBuscando=this.repositorio.findById(id);
        if(!empleadoQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun empleado con el id "+id+" agregado"
            );
        }
        Empleado empleadoEncontrado = empleadoQueEstoyBuscando.get();
        try{
            this.repositorio.delete(empleadoEncontrado);
        }catch(Exception error){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No se pudo eliminar el empleado, "+error.getMessage()
            );
        }
    }

    //modificar algunos datos de un usuario
    public EmpleadoDTO actualizarEmpleado(Integer id, Empleado datosActualizados){
        Optional<Empleado> empleadoQueEstoyBuscando=this.repositorio.findById(id);
        if(!empleadoQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun empleado con el id "+id+" agregado"
            );
        }
        Empleado empleadoEncontrado = empleadoQueEstoyBuscando.get();
        //APLIQUE VALIDACIONES SOBRE LOS DATOS QUE MANDARON DESDE EL FRONT
        //ACTUALIZO LOS CAMPOS QUE SE PERMITIERON MODIFCAR
        //NOMBRE //CORREO

        empleadoEncontrado.setCargo(datosActualizados.getCargo());
        empleadoEncontrado.setSede(datosActualizados.getSede());

        //CONCLUYO LA OPERACION EN LA BASE DE DATOS
        Empleado empleadoActualizado=this.repositorio.save(empleadoEncontrado);

        if(empleadoActualizado==null){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al actualizar el empleado en la base de datos, intenta de nuevo"
            );
        }

        return this.mapa.convertir_empleado_a_empleadoDTO(empleadoActualizado);

    }



}
