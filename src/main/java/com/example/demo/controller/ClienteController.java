package com.example.demo.controller;

import com.example.demo.model.Cliente;
import com.example.demo.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    @Autowired
    private ClienteRepository repository;

    @GetMapping // GET Geral
    public List<Cliente> listar() { return repository.findAll(); }

    @GetMapping("/{id}") // GET por ID
    public Optional<Cliente> buscar(@PathVariable Long id) { return repository.findById(id); }

    @PostMapping // POST
    public Cliente salvar(@RequestBody Cliente cliente) { return repository.save(cliente); }

    @DeleteMapping("/{id}") // DELETE
    public void deletar(@PathVariable Long id) { repository.deleteById(id); }
}