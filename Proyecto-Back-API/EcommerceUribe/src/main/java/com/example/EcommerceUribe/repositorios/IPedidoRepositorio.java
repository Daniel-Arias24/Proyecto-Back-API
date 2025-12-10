package com.example.EcommerceUribe.repositorios;

import com.example.EcommerceUribe.modelos.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IPedidoRepositorio extends JpaRepository <Pedido , Integer> {

    List<Pedido> findBymontoTotal(Integer montoTotal);
    List<Pedido> findByCostoEnvio(Integer costoEnvio);

}
