package com.example.pokedex.adapter;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.pokedex.dto.PokemonDTO;
import com.fasterxml.jackson.databind.JsonNode;

@Component
public class PokemonAdapter {
    public PokemonDTO convertir(JsonNode json) {
        PokemonDTO pokemon = new PokemonDTO();

        pokemon.setId(json.path("id").asInt());
        pokemon.setNombre(json.path("name").asText());
        pokemon.setAltura(json.path("height").asDouble()/10);
        pokemon.setPeso(json.path("weiht").asDouble()/10);

        List<String> tipos = new ArrayList<>();
        for(JsonNode tipo : json.path("types")){
            tipos.add(tipo.path("type").path("name").asText());
        }
        pokemon.setTipos(tipos);
        return pokemon;

        
    }
}
