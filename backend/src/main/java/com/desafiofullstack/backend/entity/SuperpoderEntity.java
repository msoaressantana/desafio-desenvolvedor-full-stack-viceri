package com.desafiofullstack.backend.entity;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "superpoderes")
public class SuperpoderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String superpoder;

    @Column(length = 250)
    private String descricao;

    @ManyToMany(mappedBy = "superpoderes")
    private Set<HeroEntity> heroi = new HashSet<>();

    public SuperpoderEntity() {}

    public SuperpoderEntity(String superpoder, String descricao) {
        this.superpoder = superpoder;
        this.descricao = descricao;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSuperpoder() {
        return superpoder;
    }

    public void setSuperpoder(String superpoder) {
        this.superpoder = superpoder;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Set<HeroEntity> getHeroi() {
        return heroi;
    }

    public void setHeroi(Set<HeroEntity> heroi) {
        this.heroi = heroi;
    }
}
