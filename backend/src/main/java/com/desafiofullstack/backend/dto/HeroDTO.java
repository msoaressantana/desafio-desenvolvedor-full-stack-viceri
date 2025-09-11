package com.desafiofullstack.backend.dto;

import java.time.LocalDate;
import java.util.Set;

public class HeroDTO {

    private Long id;
    private String nome;
    private String nomeHeroi;
    private LocalDate dataNascimento;
    private Double altura;
    private Double peso;

    // Para request: enviar apenas os IDs dos superpoderes escolhidos
    private Set<Long> superpoderIds;

    // Para response: devolver os detalhes completos dos superpoderes
    private Set<SuperpoderDTO> superpoderes;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNomeHeroi() {
        return nomeHeroi;
    }

    public void setNomeHeroi(String nomeHeroi) {
        this.nomeHeroi = nomeHeroi;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Double getAltura() {
        return altura;
    }

    public void setAltura(Double altura) {
        this.altura = altura;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Set<Long> getSuperpoderIds() {
        return superpoderIds;
    }

    public void setSuperpoderIds(Set<Long> superpoderIds) {
        this.superpoderIds = superpoderIds;
    }

    public Set<SuperpoderDTO> getSuperpoderes() {
        return superpoderes;
    }

    public void setSuperpoderes(Set<SuperpoderDTO> superpoderes) {
        this.superpoderes = superpoderes;
    }
}
