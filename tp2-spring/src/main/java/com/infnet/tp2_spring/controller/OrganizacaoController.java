package com.infnet.tp2_spring.controller;

import com.infnet.tp2_spring.model.Organizacao;
import com.infnet.tp2_spring.repository.OrganizacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/organizacoes")
public class OrganizacaoController {

    @Autowired
    private OrganizacaoRepository repository;

    @GetMapping
    public List<Organizacao> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Organizacao criar(@RequestBody Organizacao nova) {
        return repository.save(nova);
    }
}