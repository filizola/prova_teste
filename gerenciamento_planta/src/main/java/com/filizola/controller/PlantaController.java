package com.filizola.controller;


import com.filizola.entity.Planta;
import com.filizola.service.PlantaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/plantas")
public class PlantaController {

    private final PlantaService plantaService;

    public PlantaController(PlantaService plantaService) {
        this.plantaService = plantaService;
    }

    @PostMapping
    public Planta criar(@Valid @RequestBody Planta planta) {
        return plantaService.criarPlanta(planta);
    }

    @PutMapping("/{id}")
    public Planta atualizar(@PathVariable Long id, @Valid @RequestBody Planta planta) {
        return plantaService.atualizarPlanta(id, planta);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        plantaService.excluirPlanta(id);
    }

    @GetMapping("/{codigo}")
    public Optional<Planta> buscarPorCodigo(@PathVariable String codigo) {
        return plantaService.buscarPorCodigo(codigo);
    }

    @GetMapping
    public List<Planta> listarTodas() {
        return plantaService.listarTodas();
    }
}
