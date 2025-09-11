package com.desafiofullstack.backend.controller;

import com.desafiofullstack.backend.dto.SuperpoderDTO;
import com.desafiofullstack.backend.repository.SuperpoderRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/superpoderes")
@CrossOrigin(origins = "http://localhost:4200")
public class SuperpoderController {

    private final SuperpoderRepository superpoderRepository;

    public SuperpoderController(SuperpoderRepository superpoderRepository) {
        this.superpoderRepository = superpoderRepository;
    }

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
