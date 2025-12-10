package com.example.EcommerceUribe.Servicios;

import com.example.EcommerceUribe.modelos.DTOS.ProductoDTO;
import com.example.EcommerceUribe.modelos.Producto;
import com.example.EcommerceUribe.modelos.mapas.IProductoMapa;
import com.example.EcommerceUribe.repositorios.IProductoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServicio {

    @Autowired
    private IProductoRepositorio repositorio;

    @Autowired
    private IProductoMapa mapa;

    public ProductoDTO guardarProducto(Producto datosProducto) {
        //LOGICA DE NEGOCIO

        //Validación de que el nombre del producto no esté vacío
        if (datosProducto.getNombre() == null || datosProducto.getNombre().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El nombre del producto es obligatorio"
            );
        }

        //Validación de que la marca no esté vacía
        if (datosProducto.getMarca() == null || datosProducto.getMarca().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "La marca del producto es obligatoria"
            );
        }

        //Intentar guardar el producto
        Producto productoGuardado = this.repositorio.save(datosProducto);
        if (productoGuardado == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al guardar el producto en la base de datos"
            );
        }
        return this.mapa.convertir_producto_a_productoDTO(productoGuardado);
    }

    public List<ProductoDTO> buscarTodosLosProductos(){
        List<Producto> listaDeproductosConsultados=this.repositorio.findAll();
        return this.mapa.convertir_lista_a_listadtoproducto(listaDeproductosConsultados);
    }

    public ProductoDTO buscarProductoPorId(Integer id){
        Optional<Producto> productoQueEstoyBuscando=this.repositorio.findById(id);
        if(!productoQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun producto con el id "+id+" agregado"
            );
        }
        Producto productoEncontrado = productoQueEstoyBuscando.get();
        return this.mapa.convertir_producto_a_productoDTO(productoEncontrado);
    }

    //eliminar usuario
    public void eliminarProducto(Integer id){
        Optional<Producto> productoQueEstoyBuscando=this.repositorio.findById(id);
        if(!productoQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun producto con el id "+id+" agregado"
            );
        }
        Producto productoEncontrado = productoQueEstoyBuscando.get();
        try{
            this.repositorio.delete(productoEncontrado);
        }catch(Exception error){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "No se pudo eliminar el producto, "+error.getMessage()
            );
        }
    }

    //modificar algunos datos de un usuario
    public ProductoDTO actualizarProducto(Integer id, Producto datosActualizados){
        Optional<Producto> productoQueEstoyBuscando=this.repositorio.findById(id);
        if(!productoQueEstoyBuscando.isPresent()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontro ningun producto con el id "+id+" agregado"
            );
        }
        Producto productoEncontrado = productoQueEstoyBuscando.get();
        //APLIQUE VALIDACIONES SOBRE LOS DATOS QUE MANDARON DESDE EL FRONT
        //ACTUALIZO LOS CAMPOS QUE SE PERMITIERON MODIFCAR
        //NOMBRE //CORREO

        productoEncontrado.setMarca(datosActualizados.getMarca());
        productoEncontrado.setNombre(datosActualizados.getNombre());

        //CONCLUYO LA OPERACION EN LA BASE DE DATOS
        Producto productoActualizado=this.repositorio.save(productoEncontrado);

        if(productoActualizado==null){
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Error al actualizar el producto en la base de datos, intenta nuevamente"
            );
        }

        return this.mapa.convertir_producto_a_productoDTO(productoActualizado);

    }

}
