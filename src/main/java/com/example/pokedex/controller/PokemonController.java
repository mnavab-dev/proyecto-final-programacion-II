package com.example.pokedex.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pokedex.dto.PokemonDTO;
import com.example.pokedex.service.PokemonService;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    private final PokemonService service;
    
    public PokemonController(PokemonService service){
        this.service = service;
    }
    @GetMapping("/{identificador}")
    public PokemonDTO obtenerPokemon(@PathVariable("identificador") String identificador){
        return service.obtenerPokemonDTO(identificador);
    }

}
