package com.carshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.carshop.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}