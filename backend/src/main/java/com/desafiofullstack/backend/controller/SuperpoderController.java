package com.desafiofullstack.backend.controller;

import com.desafiofullstack.backend.dto.SuperpoderDTO;
import com.desafiofullstack.backend.repository.SuperpoderRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/superpoderes")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Superpoderes", description = "Operações relacionadas aos superpoderes")
public class SuperpoderController {

    private final SuperpoderRepository superpoderRepository;

    public SuperpoderController(SuperpoderRepository superpoderRepository) {
        this.superpoderRepository = superpoderRepository;
    }

    @Operation(summary = "Lista todos os superpoderes", description = "Retorna uma lista de todos os superpoderes cadastrados no sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso"),
            @ApiResponse(responseCode = "500", description = "Erro interno no servidor")
    })
    @GetMapping
    public List<SuperpoderDTO> listarSuperpoderes() {
        return superpoderRepository.findAll().stream()
                .map(superpoder -> {
                    SuperpoderDTO dto = new SuperpoderDTO();
                    dto.setId(superpoder.getId());
                    dto.setSuperpoder(superpoder.getSuperpoder());
                    dto.setDescricao(superpoder.getDescricao());
                    return dto;
                }).collect(Collectors.toList());
    }
}
