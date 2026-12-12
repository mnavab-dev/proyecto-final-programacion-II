package com.example.pokedex.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;

import com.example.pokedex.adapter.PokemonAdapter;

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
}
