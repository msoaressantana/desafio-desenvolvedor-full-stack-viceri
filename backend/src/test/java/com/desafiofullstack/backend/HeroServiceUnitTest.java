package com.desafiofullstack.backend;

import com.desafiofullstack.backend.dto.HeroDTO;
import com.desafiofullstack.backend.entity.HeroEntity;
import com.desafiofullstack.backend.entity.SuperpoderEntity;
import com.desafiofullstack.backend.exception.HeroDuplicatedException;
import com.desafiofullstack.backend.exception.HeroNotFoundException;
import com.desafiofullstack.backend.repository.HeroRepository;
import com.desafiofullstack.backend.repository.SuperpoderRepository;
import com.desafiofullstack.backend.service.HeroService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class HeroServiceUnitTest {

    private HeroRepository heroRepository;
    private SuperpoderRepository superpoderRepository;
    private HeroService heroService;

    @BeforeEach
    void setup() {
        heroRepository = mock(HeroRepository.class);
        superpoderRepository = mock(SuperpoderRepository.class);
        heroService = new HeroService(heroRepository, superpoderRepository);
    }

    @Test
    void criarHeroiComSucesso() {
        HeroDTO dto = new HeroDTO();
        dto.setNome("Bruce Wayne");
        dto.setNomeHeroi("Batman");
        dto.setAltura(1.85);
        dto.setPeso(75.0);
        dto.setDataNascimento(LocalDate.of(1985, 1, 1));
        dto.setSuperpoderIds(Set.of(1L, 2L));

        SuperpoderEntity poderForca = new SuperpoderEntity("Força", "Força incrível");
        poderForca.setId(1L);
        SuperpoderEntity poderInteligencia = new SuperpoderEntity("Inteligência", "Genialidade estratégica");
        poderInteligencia.setId(2L);

        when(heroRepository.existsByNomeHeroi("Batman")).thenReturn(false);
        when(superpoderRepository.findAllById(Set.of(1L, 2L))).thenReturn(List.of(poderForca, poderInteligencia));
        when(heroRepository.save(any(HeroEntity.class))).thenAnswer(invocation -> {
            HeroEntity hero = invocation.getArgument(0);
            hero.setId(1L);
            return hero;
        });

        HeroDTO resultado = heroService.criar(dto);

        assertNotNull(resultado.getId());
        assertEquals("Bruce Wayne", resultado.getNome());
        assertEquals(2, resultado.getSuperpoderes().size());
    }

    @Test
    void criarHeroiComNomeDuplicadoDeveLancarExcecao() {
        HeroDTO dto = new HeroDTO();
        dto.setNomeHeroi("Batman");

        when(heroRepository.existsByNomeHeroi("Batman")).thenReturn(true);

        assertThrows(RuntimeException.class, () -> heroService.criar(dto));
    }

    @Test
    void buscarPorIdHeroiExistente() {
        HeroEntity hero = new HeroEntity();
        hero.setId(1L);
        hero.setNome("Bruce Wayne");
        hero.setNomeHeroi("Batman");

        when(heroRepository.findById(1L)).thenReturn(Optional.of(hero));

        HeroDTO dto = heroService.buscarPorId(1L);
        assertEquals("Bruce Wayne", dto.getNome());
    }

    @Test
    void buscarPorIdHeroiInexistenteDeveLancarExcecao() {
        when(heroRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> heroService.buscarPorId(1L));
    }

    @Test
    void listarHeroisComDados() {
        HeroEntity primeiroHero = new HeroEntity();
        primeiroHero.setId(1L);
        primeiroHero.setNome("Bruce Wayne");
        primeiroHero.setNomeHeroi("Batman");

        HeroEntity segundoHero = new HeroEntity();
        segundoHero.setId(2L);
        segundoHero.setNome("Clark Kent");
        segundoHero.setNomeHeroi("Superman");

        when(heroRepository.findAll()).thenReturn(List.of(primeiroHero, segundoHero));

        List<HeroDTO> heroes = heroService.listar();

        assertEquals(2, heroes.size());
        assertTrue(heroes.stream().anyMatch(h -> h.getNomeHeroi().equals("Batman")));
        assertTrue(heroes.stream().anyMatch(h -> h.getNomeHeroi().equals("Superman")));
    }

    @Test
    void listarHeroisVazio() {
        when(heroRepository.findAll()).thenReturn(Collections.emptyList());

        List<HeroDTO> heroes = heroService.listar();

        assertTrue(heroes.isEmpty());
    }

    @Test
    void atualizarHeroiComSucesso() {
        HeroEntity hero = new HeroEntity();
        hero.setId(1L);
        hero.setNome("Bruce Wayne");
        hero.setNomeHeroi("Batman");
        hero.setAltura(1.85);
        hero.setPeso(75.0);
        hero.setDataNascimento(LocalDate.of(1985, 1, 1));
        hero.setSuperpoderes(new HashSet<>());

        HeroDTO dto = new HeroDTO();
        dto.setNome("Novo Nome Teste");
        dto.setNomeHeroi("Nome Teste");
        dto.setAltura(1.86);
        dto.setPeso(76.0);
        dto.setDataNascimento(LocalDate.of(1985, 1, 2));
        dto.setSuperpoderIds(Set.of(1L));

        SuperpoderEntity poder = new SuperpoderEntity("Força", "Força incrível");
        poder.setId(1L);

        when(heroRepository.findById(1L)).thenReturn(Optional.of(hero));
        when(heroRepository.existsByNomeHeroi("Nome Teste")).thenReturn(false);
        when(superpoderRepository.findAllById(Set.of(1L))).thenReturn(List.of(poder));
        when(heroRepository.save(any(HeroEntity.class))).thenAnswer(i -> i.getArgument(0));

        HeroDTO heroAtualizado = heroService.atualizar(1L, dto);

        assertEquals("Novo Nome Teste", heroAtualizado.getNome());
        assertEquals("Nome Teste", heroAtualizado.getNomeHeroi());
        assertEquals(1, heroAtualizado.getSuperpoderes().size());
    }

    @Test
    void atualizarHeroiComNomeDuplicadoDeveLancarExcecao() {
        HeroEntity hero = new HeroEntity();
        hero.setId(1L);
        hero.setNomeHeroi("Batman");

        HeroDTO dto = new HeroDTO();
        dto.setNomeHeroi("Superman");

        when(heroRepository.findById(1L)).thenReturn(Optional.of(hero));
        when(heroRepository.existsByNomeHeroi("Superman")).thenReturn(true);

        assertThrows(RuntimeException.class, () -> heroService.atualizar(1L, dto));
    }

    @Test
    void atualizarHeroiInexistenteDeveLancarExcecao() {
        HeroDTO dto = new HeroDTO();
        when(heroRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> heroService.atualizar(1L, dto));
    }

    @Test
    void excluirHeroiExistente() {
        HeroEntity h = new HeroEntity();
        h.setId(1L);

        when(heroRepository.findById(1L)).thenReturn(Optional.of(h));

        assertDoesNotThrow(() -> heroService.excluir(1L));
        verify(heroRepository, times(1)).delete(h);
    }

    @Test
    void excluirHeroiInexistenteDeveLancarExcecao() {
        when(heroRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> heroService.excluir(1L));
    }
}
