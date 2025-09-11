package com.desafiofullstack.backend.controller;

import com.desafiofullstack.backend.dto.HeroDTO;
import com.desafiofullstack.backend.exception.HeroNotFoundException;
import com.desafiofullstack.backend.service.HeroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/herois")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Heróis", description = "Operações relacionadas aos heróis")
public class HeroController {

    private final HeroService heroService;

    public HeroController(HeroService heroService) {
        this.heroService = heroService;
    }

    @Operation(summary = "Lista todos os heróis", description = "Retorna uma lista de todos os heróis cadastrados")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping
    public ResponseEntity<List<HeroDTO>> listar() {
        List<HeroDTO> herois = heroService.listar();
        return ResponseEntity.ok(herois);
    }

    @Operation(summary = "Busca herói por ID", description = "Retorna os detalhes de um herói específico pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Herói encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Herói não encontrado",
                    content = @Content(schema = @Schema(hidden = true)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<HeroDTO> buscarPorId(@PathVariable Long id) {
        HeroDTO heroi = heroService.buscarPorId(id);
        return ResponseEntity.ok(heroi);
    }

    @Operation(summary = "Cria um novo herói", description = "Adiciona um herói ao sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Herói criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos enviados")
    })
    @PostMapping
    public ResponseEntity<Map<String, Object>> criar(@RequestBody HeroDTO dto) {
        HeroDTO hero = heroService.criar(dto);
        Map<String, Object> response = Map.of(
                "message", "Herói criado com sucesso!",
                "hero", hero
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Atualiza um herói", description = "Atualiza os dados de um herói existente pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Herói atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Herói não encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> atualizar(@PathVariable Long id, @RequestBody HeroDTO dto) {
        HeroDTO heroAtualizado = heroService.atualizar(id, dto);
        Map<String, Object> response = Map.of(
                "message", "Herói atualizado com sucesso!",
                "hero", heroAtualizado
        );
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Exclui um herói", description = "Remove um herói do sistema pelo ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Herói excluído com sucesso"),
            @ApiResponse(responseCode = "404", description = "Herói não encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> excluir(@PathVariable Long id) {
        heroService.excluir(id);
        return ResponseEntity.ok(Map.of("message", "Herói excluído com sucesso!"));
    }
}
