package com.example.pokedex.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.pokedex.service.FavoritoService;
import com.example.pokedex.service.HistorialService;
import com.example.pokedex.service.PokemonService;
import com.example.pokedex.dto.PokemonDTO;

@Controller
public class ViewController {

    private final PokemonService service;
    private final FavoritoService favoritoService;
    private final HistorialService historialService;

    public ViewController(
            PokemonService service,
            FavoritoService favoritoService,
            HistorialService historialService) {

        this.service = service;
        this.favoritoService = favoritoService;
        this.historialService = historialService;
    }

    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute("totalFavoritos",
                favoritoService.contarFavoritos());

        model.addAttribute("totalConsultas",
                historialService.contarConsultas());

        return "index";
    }

    @GetMapping("/pokemon/{identificador}")
    public String obtenerPokemon(
            @PathVariable("identificador") String identificador,
            Model model) {

        PokemonDTO pokemon = service.obtenerPokemonDTO(identificador);

        historialService.registrarConsulta(pokemon);

        model.addAttribute("pokemon", pokemon);

        return "pokemon";
    }

    @GetMapping("/buscar")
    public String buscar(
            @RequestParam("identificador") String identificador,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (identificador.isBlank()) {
            redirectAttributes.addFlashAttribute("error",
                    "Ingrese un nombre o número");

            return "redirect:/";
        }

        redirectAttributes.addAttribute("identificador",
                identificador.trim());

        return "redirect:/pokemon/{identificador}";
    }

    @GetMapping("/explorar")
    public String explorar(
            @RequestParam(name = "pagina", defaultValue = "0") int pagina,
            @RequestParam(name = "tipo", defaultValue = "") String tipo,
            @RequestParam(name = "generacion", defaultValue = "") String generacion,
            Model model) {

        pagina = Math.max(0, pagina);

        List<PokemonDTO> pokemones;

        if (!generacion.isBlank()) {
            pokemones = service.obtenerPorGeneracion(generacion, pagina);
            tipo = "";
        } else {
            pokemones = service.obtenerPorTipo(tipo, pagina);
        }

        model.addAttribute("pokemones", pokemones);
        model.addAttribute("pagina", pagina);
        model.addAttribute("tipo", tipo);
        model.addAttribute("generacion", generacion);

        return "explorar";
    }

    @GetMapping("/aleatorios")
    public String aleatorios(
            @RequestParam(name = "tipo", defaultValue = "") String tipo,
            Model model) {

        if (!tipo.isBlank()) {

            List<PokemonDTO> pokemones = service.obtenerAleatorios(tipo);

            model.addAttribute("pokemones", pokemones);

            if (pokemones.size() < 10) {
                model.addAttribute("mensaje",
                        "Hay menos de 10 Pokémon disponibles para este tipo");
            }
        }

        model.addAttribute("tipo", tipo);

        return "aleatorios";
    }
}