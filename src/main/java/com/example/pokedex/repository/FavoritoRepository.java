package com.example.pokedex.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.pokedex.model.Favorito;

@Repository
public interface FavoritoRepository extends MongoRepository<Favorito, String> {

    boolean existsByPokemonId(Integer pokemonId);

}