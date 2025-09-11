package com.desafiofullstack.backend.exception;

public class HeroNotFoundException extends RuntimeException {
    public HeroNotFoundException(Long id) {
        super("Herói com id " + id + " não encontrado");
    }
}
