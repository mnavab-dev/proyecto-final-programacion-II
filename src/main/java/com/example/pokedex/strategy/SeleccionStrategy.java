package com.example.pokedex.strategy;

import java.util.List;

public interface SeleccionStrategy {

    List<String> seleccionar(List<String> pokemones, int cantidad);

}