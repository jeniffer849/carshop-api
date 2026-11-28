package com.carshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.carshop.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
