package com.example.pokedex.client;

import com.example.pokedex.dto.EspecieDTO;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.client.HttpClientErrorException;
import com.example.pokedex.exception.PokemonNoEncontradoException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.pokedex.adapter.PokemonAdapter;
import com.example.pokedex.dto.PokemonDTO;
import com.fasterxml.jackson.databind.JsonNode;

@Component
public class PokemonClient {
        private final RestTemplate restTemplate;
        private final PokemonAdapter adapter;
        private final String url;

        public PokemonClient(
                        RestTemplate restTemplate,
                        PokemonAdapter adapter,
                        @Value("${api.pokeapi.url}") String url) {
                this.restTemplate = restTemplate;
                this.adapter = adapter;
                this.url = url;
        }

        public PokemonDTO obtenerPokemon(String identificador) {

                try {

                        JsonNode respuesta = restTemplate.getForObject(
                                        url + "/pokemon/" + identificador,
                                        JsonNode.class);

                        PokemonDTO pokemon = adapter.convertir(respuesta);

                        String nombreEspecie = respuesta.path("species")
                                        .path("name").asText();

                        JsonNode respuestaEspecie = restTemplate.getForObject(
                                        url + "/pokemon-species/" + nombreEspecie,
                                        JsonNode.class);

                        EspecieDTO especie = adapter.convertirEspecie(respuestaEspecie);

                        pokemon.setEspecie(especie);

                        return pokemon;

                } catch (HttpClientErrorException.NotFound e) {

                        throw new PokemonNoEncontradoException(
                                        "Pokémon no encontrado");
                }
        }

        public List<PokemonDTO> obtenerListado(int pagina) {

                int limite = 12;
                int offset = pagina * limite;

                JsonNode respuesta = restTemplate.getForObject(
                                url + "/pokemon?limit=" + limite + "&offset=" + offset,
                                JsonNode.class);

                List<PokemonDTO> pokemones = new ArrayList<>();

                for (JsonNode resultado : respuesta.path("results")) {

                        String nombre = resultado.path("name").asText();

                        JsonNode datos = restTemplate.getForObject(
                                        url + "/pokemon/" + nombre,
                                        JsonNode.class);

                        pokemones.add(adapter.convertir(datos));
                }

                return pokemones;
        }

        public List<PokemonDTO> obtenerPorTipo(String tipo, int pagina) {

                int limite = 12;
                int inicio = pagina * limite;

                JsonNode respuesta = restTemplate.getForObject(
                                url + "/type/" + tipo,
                                JsonNode.class);

                JsonNode resultados = respuesta.path("pokemon");

                int fin = Math.min(inicio + limite, resultados.size());

                List<PokemonDTO> pokemones = new ArrayList<>();

                for (int i = inicio; i < fin; i++) {

                        String nombre = resultados.get(i)
                                        .path("pokemon")
                                        .path("name")
                                        .asText();

                        JsonNode datos = restTemplate.getForObject(
                                        url + "/pokemon/" + nombre,
                                        JsonNode.class);

                        pokemones.add(adapter.convertir(datos));
                }

                return pokemones;
        }

        public List<PokemonDTO> obtenerPorGeneracion(String generacion, int pagina) {

                int limite = 12;
                int inicio = pagina * limite;

                JsonNode respuesta = restTemplate.getForObject(
                                url + "/generation/" + generacion,
                                JsonNode.class);

                JsonNode resultados = respuesta.path("pokemon_species");

                int fin = Math.min(inicio + limite, resultados.size());

                List<PokemonDTO> pokemones = new ArrayList<>();

                for (int i = inicio; i < fin; i++) {

                        String nombre = resultados.get(i).path("name").asText();

                        JsonNode especie = restTemplate.getForObject(
                                        url + "/pokemon-species/" + nombre,
                                        JsonNode.class);

                        for (JsonNode variedad : especie.path("varieties")) {

                                if (variedad.path("is_default").asBoolean()) {

                                        String nombrePokemon = variedad.path("pokemon")
                                                        .path("name").asText();

                                        JsonNode datos = restTemplate.getForObject(
                                                        url + "/pokemon/" + nombrePokemon,
                                                        JsonNode.class);

                                        pokemones.add(adapter.convertir(datos));

                                        break;
                                }
                        }
                }

                return pokemones;
        }

        public List<String> obtenerNombresPorTipo(String tipo) {

                JsonNode respuesta = restTemplate.getForObject(
                                url + "/type/" + tipo,
                                JsonNode.class);

                List<String> nombres = new ArrayList<>();

                for (JsonNode resultado : respuesta.path("pokemon")) {

                        String nombre = resultado.path("pokemon")
                                        .path("name")
                                        .asText();

                        nombres.add(nombre);
                }

                return nombres;
        }

        public List<PokemonDTO> obtenerPorNombres(List<String> nombres) {

                List<PokemonDTO> pokemones = new ArrayList<>();

                for (String nombre : nombres) {

                        JsonNode datos = restTemplate.getForObject(
                                        url + "/pokemon/" + nombre,
                                        JsonNode.class);

                        pokemones.add(adapter.convertir(datos));
                }

                return pokemones;
        }
}
