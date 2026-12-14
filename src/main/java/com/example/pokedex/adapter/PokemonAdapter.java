package com.example.pokedex.adapter;
import com.example.pokedex.dto.EspecieDTO;
import java.util.ArrayList;
import java.util.List;


import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;
import com.example.pokedex.dto.PokemonDTO;
import com.example.pokedex.dto.EstadisticaDTO;
import com.example.pokedex.dto.HabilidadDTO;

@Component
public class PokemonAdapter {

    public PokemonDTO convertir(JsonNode json) {

        PokemonDTO pokemon = new PokemonDTO();

        pokemon.setId(json.path("id").asInt());
        pokemon.setNombre(json.path("name").asText());
        pokemon.setAltura(json.path("height").asDouble() / 10);
        pokemon.setPeso(json.path("weight").asDouble() / 10);

        pokemon.setImagen(json.path("sprites")
                .path("front_default").asText(null));

        pokemon.setImagenShiny(json.path("sprites")
                .path("front_shiny").asText(null));

        pokemon.setExperienciaBase(
                json.path("base_experience").isNumber()
                ? json.path("base_experience").asInt()
                : null);

        List<String> tipos = new ArrayList<>();

        for (JsonNode tipo : json.path("types")) {
            tipos.add(tipo.path("type").path("name").asText());
        }

        pokemon.setTipos(tipos);

        List<EstadisticaDTO> estadisticas = new ArrayList<>();

        for (JsonNode stat : json.path("stats")) {

            EstadisticaDTO estadistica = new EstadisticaDTO();

            estadistica.setNombre(
                    stat.path("stat").path("name").asText());

            estadistica.setValor(
                    stat.path("base_stat").asInt());

            estadisticas.add(estadistica);
        }

        pokemon.setEstadisticas(estadisticas);

        List<HabilidadDTO> habilidades = new ArrayList<>();

        for (JsonNode ability : json.path("abilities")) {

            HabilidadDTO habilidad = new HabilidadDTO();

            habilidad.setNombre(
                    ability.path("ability").path("name").asText());

            habilidad.setOculta(
                    ability.path("is_hidden").asBoolean());

            habilidades.add(habilidad);
        }

        pokemon.setHabilidades(habilidades);

        List<String> movimientos = new ArrayList<>();

        for (JsonNode move : json.path("moves")) {
            movimientos.add(
                    move.path("move").path("name").asText());
        }

        pokemon.setCantidadMovimientos(movimientos.size());
        pokemon.setMovimientos(movimientos);

        return pokemon;
        

        
    }

    public EspecieDTO convertirEspecie(JsonNode json) {

    EspecieDTO especie = new EspecieDTO();

    especie.setGeneracion(
            json.path("generation").path("name").asText(null));

    especie.setHabitat(
            json.path("habitat").path("name").asText(null));

    especie.setColor(
            json.path("color").path("name").asText(null));

    especie.setForma(
            json.path("shape").path("name").asText(null));

    especie.setTasaCaptura(
            json.path("capture_rate").asInt());

    especie.setLegendario(
            json.path("is_legendary").asBoolean());

    especie.setMitico(
            json.path("is_mythical").asBoolean());

    List<String> gruposHuevo = new ArrayList<>();

    for (JsonNode grupo : json.path("egg_groups")) {
        gruposHuevo.add(grupo.path("name").asText());
    }

    especie.setGruposHuevo(gruposHuevo);

    for (JsonNode genus : json.path("genera")) {

        String idioma = genus.path("language")
                .path("name").asText();

        if (idioma.equals("en")) {
            especie.setCategoria(genus.path("genus").asText());
        }

        if (idioma.equals("es")) {
            especie.setCategoria(genus.path("genus").asText());
            break;
        }
    }

    especie.setRegion(obtenerRegion(especie.getGeneracion()));

    return especie;
}
private String obtenerRegion(String generacion) {

    if (generacion == null) {
        return "Desconocida";
    }

    return switch (generacion) {
        case "generation-i" -> "Kanto";
        case "generation-ii" -> "Johto";
        case "generation-iii" -> "Hoenn";
        case "generation-iv" -> "Sinnoh";
        case "generation-v" -> "Unova";
        case "generation-vi" -> "Kalos";
        case "generation-vii" -> "Alola";
        case "generation-viii" -> "Galar";
        case "generation-ix" -> "Paldea";
        default -> "Desconocida";
    };
}
    
}