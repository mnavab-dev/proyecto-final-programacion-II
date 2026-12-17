package com.example.pokedex.model;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "favoritos")
public class Favorito {

    @Id
    private String id;

    private Integer pokemonId;
    private String nombre;
    private String imagen;
    private List<String> tipos;
    private LocalDateTime fechaAgregado;

}