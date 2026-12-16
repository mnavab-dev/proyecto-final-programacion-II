package com.example.pokedex.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.pokedex.client.PokemonClient;
import com.example.pokedex.dto.PokemonDTO;

@Service
public class PokemonService {

    private final PokemonClient client;

    public PokemonService(PokemonClient client) {
        this.client = client;
    }

    public PokemonDTO obtenerPokemonDTO(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException("Se debe ingresar un nombre o ID");
        }
        return client.obtenerPokemon(identificador.trim().toLowerCase());
    }

    public List<PokemonDTO> obtenerListado(int pagina) {

        if (pagina < 0) {
            pagina = 0;
        }

        return client.obtenerListado(pagina);
    }

    public List<PokemonDTO> obtenerPorTipo(String tipo, int pagina) {

        if (tipo == null || tipo.isBlank()) {
            return obtenerListado(pagina);
        }

        if (pagina < 0) {
            pagina = 0;
        }

        return client.obtenerPorTipo(tipo.trim().toLowerCase(), pagina);
    }

}
