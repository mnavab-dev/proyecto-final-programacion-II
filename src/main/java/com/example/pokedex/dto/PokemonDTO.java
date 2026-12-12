package com.example.pokedex.dto;
import java.util.List;
import lombok.Data;

@Data
public class PokemonDTO {
    private Integer id;
    private String nombre;
    private Double altura;
    private String imagen;
    private List <String> tipos;
    public void setPeso(double d) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setPeso'");
    }
}
