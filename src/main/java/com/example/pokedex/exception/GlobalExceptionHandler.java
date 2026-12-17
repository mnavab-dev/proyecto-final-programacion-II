package com.example.pokedex.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PokemonNoEncontradoException.class)
    public String errorPokemon(PokemonNoEncontradoException e, Model model) {

        model.addAttribute("error", e.getMessage());

        return "error";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String errorValidacion(IllegalArgumentException e, Model model) {

        model.addAttribute("error", e.getMessage());

        return "error";
    }

    @ExceptionHandler(HttpClientErrorException.NotFound.class)
    public String noEncontrado(Model model) {

        model.addAttribute("error", "No se encontraron resultados");

        return "error";
    }

    @ExceptionHandler(RestClientException.class)
    public String errorApi(Model model) {

        model.addAttribute("error", "Error al consultar PokeAPI");

        return "error";
    }

    @ExceptionHandler(DataAccessException.class)
    public String errorMongo(Model model) {

        model.addAttribute("error", "Error al acceder a MongoDB");

        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String errorGeneral(Model model) {

        model.addAttribute("error", "Ha ocurrido un error inesperado");

        return "error";
    }
}