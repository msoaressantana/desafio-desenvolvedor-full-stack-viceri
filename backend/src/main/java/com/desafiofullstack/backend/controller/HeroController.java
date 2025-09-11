package com.desafiofullstack.backend.controller;

import com.desafiofullstack.backend.dto.HeroDTO;
import com.desafiofullstack.backend.service.HeroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/herois")
@CrossOrigin(origins = "http://localhost:4200")
public class HeroController {

    private final HeroService heroService;

    public HeroController(HeroService heroService) {
        this.heroService = heroService;
    }

    @GetMapping
    public ResponseEntity<List<HeroDTO>> listar() {
        return ResponseEntity.ok(heroService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HeroDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(heroService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<HeroDTO> criar(@RequestBody HeroDTO dto) {
        return new ResponseEntity<>(heroService.criar(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HeroDTO> atualizar(@PathVariable Long id, @RequestBody HeroDTO dto) {
        return ResponseEntity.ok(heroService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        heroService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
