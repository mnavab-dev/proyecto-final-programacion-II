package com.example.pokedex.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.pokedex.service.FavoritoService;

@Controller
public class FavoritoController {

    private final FavoritoService service;

    public FavoritoController(FavoritoService service) {
        this.service = service;
    }

    @GetMapping("/favoritos")
    public String obtenerFavoritos(Model model) {

        model.addAttribute("favoritos", service.obtenerFavoritos());

        return "favoritos";
    }

    @PostMapping("/favoritos/agregar/{pokemonId}")
    public String agregarFavorito(
            @PathVariable("pokemonId") Integer pokemonId,
            RedirectAttributes redirectAttributes) {

        try {
            service.agregarFavorito(pokemonId);
            redirectAttributes.addFlashAttribute("mensaje",
                    "Pokémon agregado a favoritos");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("mensaje",
                    e.getMessage());
        }

        return "redirect:/pokemon/" + pokemonId;
    }

    @PostMapping("/favoritos/eliminar/{id}")
    public String eliminarFavorito(@PathVariable("id") String id) {

        service.eliminarFavorito(id);

        return "redirect:/favoritos";
    }
}