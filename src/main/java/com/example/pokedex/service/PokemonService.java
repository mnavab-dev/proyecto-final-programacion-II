package com.example.pokedex.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;

import com.example.pokedex.client.PokemonClient;
import com.example.pokedex.dto.PokemonDTO;
import com.example.pokedex.strategy.SeleccionStrategy;

@Service
public class PokemonService {

    private final PokemonClient client;
    private final SeleccionStrategy aleatoria;
    private final SeleccionStrategy ordenada;

    public PokemonService(
            PokemonClient client,
            @Qualifier("seleccionAleatoria") SeleccionStrategy aleatoria,
            @Qualifier("seleccionOrdenada") SeleccionStrategy ordenada) {

        this.client = client;
        this.aleatoria = aleatoria;
        this.ordenada = ordenada;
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

        pagina = Math.max(0, pagina);

        List<String> nombres = client.obtenerNombresPorTipo(
                tipo.trim().toLowerCase());

        List<String> disponibles = nombres.stream()
                .skip((long) pagina * 12)
                .toList();

        List<String> seleccionados = ordenada.seleccionar(disponibles, 12);

        return client.obtenerPorNombres(seleccionados);
    }

    public List<PokemonDTO> obtenerPorGeneracion(String generacion, int pagina) {

        if (generacion == null || generacion.isBlank()) {
            return obtenerListado(pagina);
        }

        if (pagina < 0) {
            pagina = 0;
        }

        return client.obtenerPorGeneracion(generacion.trim(), pagina);
    }

    public List<PokemonDTO> obtenerAleatorios(String tipo) {

        if (tipo == null || tipo.isBlank()) {
            throw new IllegalArgumentException("Debe seleccionar un tipo");
        }

        List<String> nombres = client.obtenerNombresPorTipo(
                tipo.trim().toLowerCase());

        List<String> seleccionados = aleatoria.seleccionar(nombres, 10);

        return client.obtenerPorNombres(seleccionados);
    }
}