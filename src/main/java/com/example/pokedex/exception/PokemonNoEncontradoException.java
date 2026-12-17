package com.example.pokedex.exception;

public class PokemonNoEncontradoException extends RuntimeException {

    public PokemonNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}