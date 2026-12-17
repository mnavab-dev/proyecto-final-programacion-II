package com.example.pokedex.strategy;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class SeleccionOrdenada implements SeleccionStrategy {

    @Override
    public List<String> seleccionar(List<String> pokemones, int cantidad) {

        List<String> lista = pokemones.stream().distinct().toList();

        int limite = Math.min(cantidad, lista.size());

        return lista.subList(0, limite);
    }
}