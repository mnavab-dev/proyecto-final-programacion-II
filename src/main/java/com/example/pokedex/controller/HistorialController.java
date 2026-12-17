package com.example.pokedex.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;

import com.example.pokedex.model.Consulta;
import com.example.pokedex.service.HistorialService;

@Controller
public class HistorialController {

    private final HistorialService service;

    public HistorialController(HistorialService service) {
        this.service = service;
    }

    @GetMapping("/historial")
    public String obtenerHistorial(
            @RequestParam(name = "nombre", defaultValue = "") String nombre,
            @RequestParam(name = "tipo", defaultValue = "") String tipo,
            @RequestParam(name = "pagina", defaultValue = "0") int pagina,
            Model model) {

        pagina = Math.max(0, pagina);

        Page<Consulta> consultas = service.obtenerHistorial(
                nombre, tipo, pagina);

        model.addAttribute("consultas", consultas.getContent());
        model.addAttribute("pagina", pagina);
        model.addAttribute("totalPaginas", consultas.getTotalPages());
        model.addAttribute("nombre", nombre);
        model.addAttribute("tipo", tipo);

        return "historial";
    }
}