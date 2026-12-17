package com.example.pokedex.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.pokedex.dto.PokemonDTO;
import com.example.pokedex.model.Favorito;
import com.example.pokedex.repository.FavoritoRepository;

@Service
public class FavoritoService {

    private final FavoritoRepository repository;
    private final PokemonService pokemonService;

    public FavoritoService(
            FavoritoRepository repository,
            PokemonService pokemonService) {

        this.repository = repository;
        this.pokemonService = pokemonService;
    }

    public Favorito agregarFavorito(Integer pokemonId) {

        if (repository.existsByPokemonId(pokemonId)) {
            throw new IllegalArgumentException(
                    "El Pokémon ya está en favoritos");
        }

        PokemonDTO pokemon = pokemonService.obtenerPokemonDTO(
                pokemonId.toString());

        Favorito favorito = new Favorito();

        favorito.setPokemonId(pokemon.getId());
        favorito.setNombre(pokemon.getNombre());
        favorito.setImagen(pokemon.getImagen());
        favorito.setTipos(pokemon.getTipos());
        favorito.setFechaAgregado(LocalDateTime.now());

        return repository.save(favorito);
    }

    public List<Favorito> obtenerFavoritos() {

        return repository.findAll();
    }

    public void eliminarFavorito(String id) {

        repository.deleteById(id);
    }

    public long contarFavoritos() {

        return repository.count();
    }
}