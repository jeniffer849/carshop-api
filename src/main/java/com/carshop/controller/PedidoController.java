package com.carshop.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.carshop.model.Pedido;
import com.carshop.model.Produto;
import com.carshop.repository.PedidoRepository;
import com.carshop.repository.ProdutoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(PedidoRepository pedidoRepository,
                            ProdutoRepository produtoRepository) {

        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
    }

    @PostMapping
    public Pedido salvar(@Valid @RequestBody Pedido pedido) {

        Produto produto = produtoRepository
                .findById(pedido.getProdutoId())
                .orElseThrow();

        BigDecimal valorTotal =
                produto.getPreco().multiply(
                        BigDecimal.valueOf(
                                pedido.getQuantidade()));

        pedido.setValorTotal(valorTotal);

        produto.setEstoque(
                produto.getEstoque()
                - pedido.getQuantidade());

        produtoRepository.save(produto);

        return pedidoRepository.save(pedido);
    }

    @GetMapping
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Pedido atualizar(@PathVariable Long id,
                            @Valid @RequestBody Pedido pedido) {

        pedido.setId(id);
        return pedidoRepository.save(pedido);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        pedidoRepository.deleteById(id);
    }
}