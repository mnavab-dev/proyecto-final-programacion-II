package com.example.pokedex.dto;

import lombok.Data;
import java.util.List;

@Data
public class PokemonDTO {
    private EspecieDTO especie;
    private Integer id;
    private String nombre;
    private Double altura;
    private Double peso;
    private String imagen;
    private List<String> tipos;

    private String imagenShiny;
    private Integer cantidadMovimientos;
    private Integer experienciaBase;
    private List <EstadisticaDTO> estadisticas;
    private List <HabilidadDTO> habilidades;
    private List <String> movimientos;

}