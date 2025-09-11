package com.desafiofullstack.backend.controller;

import com.desafiofullstack.backend.dto.HeroDTO;
import com.desafiofullstack.backend.exception.HeroNotFoundException;
import com.desafiofullstack.backend.service.HeroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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
        List<HeroDTO> herois = heroService.listar();
        return ResponseEntity.ok(herois);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HeroDTO> buscarPorId(@PathVariable Long id) {
        HeroDTO heroi = heroService.buscarPorId(id);
        return ResponseEntity.ok(heroi);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> criar(@RequestBody HeroDTO dto) {
        HeroDTO hero = heroService.criar(dto);
        Map<String, Object> response = Map.of(
                "message", "Herói criado com sucesso!",
                "hero", hero
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> atualizar(@PathVariable Long id, @RequestBody HeroDTO dto) {
        HeroDTO heroAtualizado = heroService.atualizar(id, dto);
        Map<String, Object> response = Map.of(
                "message", "Herói atualizado com sucesso!",
                "hero", heroAtualizado
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> excluir(@PathVariable Long id) {
        heroService.excluir(id);
        return ResponseEntity.ok(Map.of("message", "Herói excluído com sucesso!"));
    }
}
