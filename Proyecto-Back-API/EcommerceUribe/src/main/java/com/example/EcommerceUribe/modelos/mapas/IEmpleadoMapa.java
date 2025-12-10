package com.example.EcommerceUribe.modelos.mapas;

import com.example.EcommerceUribe.modelos.DTOS.EmpleadoDTO;
import com.example.EcommerceUribe.modelos.Empleado;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IEmpleadoMapa {

    @Mapping(source = "cargo", target = "cargo")
    @Mapping(source = "salario", target = "salario")
    @Mapping(source = "sede", target = "sede")
    EmpleadoDTO convertir_empleado_a_empleadoDTO(Empleado empleado);
    List<EmpleadoDTO> convertir_lista_a_listadtoempleado(List<Empleado> lista);

}
