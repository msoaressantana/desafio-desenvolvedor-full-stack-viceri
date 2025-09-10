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

    @Column(name = "superpoder", length = 50, nullable = false)
    private String superpoder;

    @Column(length = 250)
    private String descricao;

    @ManyToMany(mappedBy = "superpoderes")
    private Set<HeroEntity> herois = new HashSet<>();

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

    public Set<HeroEntity> getHerois() {
        return herois;
    }

    public void setHerois(Set<HeroEntity> herois) {
        this.herois = herois;
    }
}
