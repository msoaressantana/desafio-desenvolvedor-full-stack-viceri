package com.desafiofullstack.backend.repository;

import com.desafiofullstack.backend.entity.SuperpoderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SuperpoderRepository extends JpaRepository<SuperpoderEntity, Long> {
}
