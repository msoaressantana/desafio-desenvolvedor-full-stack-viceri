package com.desafiofullstack.backend.repository;

import com.desafiofullstack.backend.entity.HeroEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HeroRepository extends JpaRepository <HeroEntity, Long> {
    boolean existsByNomeHeroi(String nomeHeroi);
}
