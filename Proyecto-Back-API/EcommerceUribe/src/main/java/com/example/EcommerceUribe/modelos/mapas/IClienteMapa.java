package com.example.EcommerceUribe.modelos.mapas;

import com.example.EcommerceUribe.modelos.Cliente;
import com.example.EcommerceUribe.modelos.DTOS.ClienteDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IClienteMapa {

    @Mapping(source = "id", target = "id")
    @Mapping(source = "direccion", target = "direccion")
    @Mapping(source = "refrenciaPago", target = "refrenciaPago")
    @Mapping(source = "departamentos", target = "departamentos")
    @Mapping(source = "ciudad", target = "ciudad")
    ClienteDTO convertir_cliente_a_clienteDTO(Cliente cliente);
    List<ClienteDTO> convertir_lista_a_listadtocliete(List<Cliente> lista);

}
