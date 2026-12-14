package com.example.pokedex.dto;

import java.util.List;

import lombok.Data;

@Data
public class EspecieDTO {
    private String categoria;
    private String generacion;
    private String region;
    private String habitat;
    private String color;
    private String forma;
    private Integer tasaCaptura;
    private Boolean legendario;
    private Boolean mitico;
    private List<String> gruposHuevo;


}
