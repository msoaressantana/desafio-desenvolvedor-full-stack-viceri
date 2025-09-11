package com.desafiofullstack.backend.service;

import com.desafiofullstack.backend.dto.HeroDTO;
import com.desafiofullstack.backend.dto.SuperpoderDTO;
import com.desafiofullstack.backend.entity.HeroEntity;
import com.desafiofullstack.backend.entity.SuperpoderEntity;
import com.desafiofullstack.backend.exception.HeroDuplicatedException;
import com.desafiofullstack.backend.exception.HeroNotFoundException;
import com.desafiofullstack.backend.repository.HeroRepository;
import com.desafiofullstack.backend.repository.SuperpoderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HeroService {

    private final HeroRepository heroRepository;
    private final SuperpoderRepository superpoderRepository;

    public HeroService(HeroRepository heroRepository, SuperpoderRepository superpoderRepository) {
        this.heroRepository = heroRepository;
        this.superpoderRepository = superpoderRepository;
    }

    // Listar todos os heróis
    public List<HeroDTO> listar() {
        return heroRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Buscar por ID
    public HeroDTO buscarPorId(Long id) {
        HeroEntity heroi = heroRepository.findById(id)
                .orElseThrow(() -> new HeroNotFoundException(id));
        return mapToDTO(heroi);
    }

    // Criar novo herói
    public HeroDTO criar(HeroDTO dto) {
        if (heroRepository.existsByNomeHeroi(dto.getNomeHeroi())) {
            throw new HeroDuplicatedException(dto.getNomeHeroi());
        }

        HeroEntity hero = new HeroEntity();
        hero.setNome(dto.getNome());
        hero.setNomeHeroi(dto.getNomeHeroi());
        hero.setAltura(dto.getAltura());
        hero.setPeso(dto.getPeso());
        hero.setDataNascimento(dto.getDataNascimento());

        // Buscar superpoderes no banco
        List<SuperpoderEntity> poderes = superpoderRepository.findAllById(dto.getSuperpoderIds());
        hero.setSuperpoderes(poderes.stream().collect(Collectors.toSet()));

        hero = heroRepository.save(hero);
        return mapToDTO(hero);
    }

    // Atualizar herói
    public HeroDTO atualizar(Long id, HeroDTO dto) {
        HeroEntity hero = heroRepository.findById(id)
                .orElseThrow(() -> new HeroNotFoundException(id));

        if (!hero.getNomeHeroi().equals(dto.getNomeHeroi()) && heroRepository.existsByNomeHeroi(dto.getNomeHeroi())) {
            throw new HeroDuplicatedException(dto.getNomeHeroi());
        }

        hero.setNome(dto.getNome());
        hero.setNomeHeroi(dto.getNomeHeroi());
        hero.setAltura(dto.getAltura());
        hero.setPeso(dto.getPeso());
        hero.setDataNascimento(dto.getDataNascimento());

        List<SuperpoderEntity> poderes = superpoderRepository.findAllById(dto.getSuperpoderIds());
        hero.setSuperpoderes(poderes.stream().collect(Collectors.toSet()));

        hero = heroRepository.save(hero);
        return mapToDTO(hero);
    }

    // Excluir herói
    public void excluir(Long id) {
        HeroEntity heroi = heroRepository.findById(id)
                .orElseThrow(() -> new HeroNotFoundException(id));
        heroRepository.delete(heroi);
    }

    // Mapper Entity -> DTO
    private HeroDTO mapToDTO(HeroEntity hero) {
        HeroDTO dto = new HeroDTO();
        dto.setId(hero.getId());
        dto.setNome(hero.getNome());
        dto.setNomeHeroi(hero.getNomeHeroi());
        dto.setAltura(hero.getAltura());
        dto.setPeso(hero.getPeso());
        dto.setDataNascimento(hero.getDataNascimento());

        dto.setSuperpoderes(hero.getSuperpoderes().stream()
                .map(sp -> {
                    SuperpoderDTO spDto = new SuperpoderDTO();
                    spDto.setId(sp.getId());
                    spDto.setSuperpoder(sp.getSuperpoder());
                    spDto.setDescricao(sp.getDescricao());
                    return spDto;
                }).collect(Collectors.toSet())
        );

        dto.setSuperpoderIds(hero.getSuperpoderes().stream()
                .map(SuperpoderEntity::getId)
                .collect(Collectors.toSet())
        );

        return dto;
    }
}
