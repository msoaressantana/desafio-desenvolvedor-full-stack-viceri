package com.desafiofullstack.backend.exception;

public class HeroDuplicatedException extends RuntimeException {
    public HeroDuplicatedException(String nomeHeroi) {
        super("O nome de herói '" + nomeHeroi + "' já está em uso");
    }
}