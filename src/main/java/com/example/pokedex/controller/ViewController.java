package com.example.pokedex.controller;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.pokedex.service.PokemonService;

@Controller
public class ViewController {

    private final PokemonService service;

    public ViewController(PokemonService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/pokemon/{identificador}")
    public String obtenerPokemon(
            @PathVariable("identificador") String identificador,
            Model model) {

        model.addAttribute("pokemon",
                service.obtenerPokemonDTO(identificador));

        return "pokemon";
    }
    @GetMapping("/buscar")
public String buscar(
        @RequestParam("identificador") String identificador,
        Model model,
        RedirectAttributes redirectAttributes) {

    if (identificador.isBlank()) {
        model.addAttribute("error", "Ingrese un nombre o número");
        return "index";
    }

    redirectAttributes.addAttribute("identificador",
            identificador.trim());

    return "redirect:/pokemon/{identificador}";
}
}