package com.example.demo.controller;

import com.example.demo.model.Pedido;
import com.example.demo.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired
    private PedidoRepository repository;

    @GetMapping
    public List<Pedido> listar() { return repository.findAll(); }

    @GetMapping("/{id}")
    public Optional<Pedido> buscar(@PathVariable Long id) { return repository.findById(id); }

    @PostMapping
    public Pedido salvar(@RequestBody Pedido pedido) { return repository.save(pedido); }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) { repository.deleteById(id); }
}