package com.example.pokedex.strategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class SeleccionAleatoria implements SeleccionStrategy {

    @Override
    public List<String> seleccionar(List<String> pokemones, int cantidad) {

        List<String> copia = new ArrayList<>(pokemones.stream().distinct().toList());

        Collections.shuffle(copia);

        int limite = Math.min(cantidad, copia.size());

        return copia.subList(0, limite);
    }
}