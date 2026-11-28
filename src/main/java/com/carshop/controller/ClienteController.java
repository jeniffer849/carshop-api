package com.carshop.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.carshop.model.Cliente;
import com.carshop.repository.ClienteRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository repository;

    public ClienteController(ClienteRepository repository) {
       this.repository = repository;
   }

    @PostMapping
    public Cliente salvar(@Valid @RequestBody Cliente cliente) {
        return repository.save(cliente);
    }

    @GetMapping
    public List<Cliente> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Cliente buscar(@PathVariable Long id) {
       return repository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Cliente atualizar(@PathVariable Long id,
                            @Valid @RequestBody Cliente cliente) {

        cliente.setId(id);
        return repository.save(cliente);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) { 
        repository.deleteById(id);
    }
}