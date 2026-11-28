package com.carshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.carshop.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}