package com.example.pokedex.client;
import com.example.pokedex.dto.EspecieDTO;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.pokedex.adapter.PokemonAdapter;
import com.example.pokedex.dto.PokemonDTO;
import com.fasterxml.jackson.databind.JsonNode;

@Component
public class PokemonClient {
    private final RestTemplate restTemplate;
    private final PokemonAdapter adapter;
    private final String url;

    public PokemonClient(
            RestTemplate restTemplate,
            PokemonAdapter adapter,
            @Value("${api.pokeapi.url}") String url) {
        this.restTemplate = restTemplate;
        this.adapter = adapter;
        this.url = url;
    }

public PokemonDTO obtenerPokemon(String identificador) {

    JsonNode respuesta = restTemplate.getForObject(
            url + "/pokemon/" + identificador,
            JsonNode.class
    );

    PokemonDTO pokemon = adapter.convertir(respuesta);

    String nombreEspecie = respuesta.path("species")
            .path("name").asText();

    JsonNode respuestaEspecie = restTemplate.getForObject(
            url + "/pokemon-species/" + nombreEspecie,
            JsonNode.class
    );

    EspecieDTO especie = adapter.convertirEspecie(respuestaEspecie);

    pokemon.setEspecie(especie);

    return pokemon;
}
public List<PokemonDTO> obtenerListado(int pagina) {

    int limite = 12;
    int offset = pagina * limite;

    JsonNode respuesta = restTemplate.getForObject(
            url + "/pokemon?limit=" + limite + "&offset=" + offset,
            JsonNode.class
    );

    List<PokemonDTO> pokemones = new ArrayList<>();

    for (JsonNode resultado : respuesta.path("results")) {

        String nombre = resultado.path("name").asText();

        JsonNode datos = restTemplate.getForObject(
                url + "/pokemon/" + nombre,
                JsonNode.class
        );

        pokemones.add(adapter.convertir(datos));
    }

    return pokemones;
}
}

