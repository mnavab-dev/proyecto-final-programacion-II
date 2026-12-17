package com.example.pokedex.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.example.pokedex.dto.PokemonDTO;
import com.example.pokedex.model.Consulta;
import com.example.pokedex.repository.ConsultaRepository;

@Service
public class HistorialService {

    private final ConsultaRepository repository;

    public HistorialService(ConsultaRepository repository) {
        this.repository = repository;
    }

    public void registrarConsulta(PokemonDTO pokemon) {

        Consulta consulta = new Consulta();

        consulta.setPokemonId(pokemon.getId());
        consulta.setNombre(pokemon.getNombre());
        consulta.setImagen(pokemon.getImagen());
        consulta.setTipos(pokemon.getTipos());
        consulta.setAltura(pokemon.getAltura());
        consulta.setPeso(pokemon.getPeso());
        consulta.setExperienciaBase(pokemon.getExperienciaBase());
        consulta.setFechaHora(LocalDateTime.now());

        if (pokemon.getEspecie() != null) {
            consulta.setGeneracion(pokemon.getEspecie().getGeneracion());
        }

        repository.save(consulta);
    }

    public Page<Consulta> obtenerHistorial(
            String nombre, String tipo, int pagina) {

        Pageable pageable = PageRequest.of(Math.max(0, pagina), 10);

        if (nombre != null && !nombre.isBlank()) {
            return repository.findByNombreContainingIgnoreCaseOrderByFechaHoraDesc(
                    nombre.trim(), pageable);
        }

        if (tipo != null && !tipo.isBlank()) {
            return repository.findByTiposContainingOrderByFechaHoraDesc(
                    tipo, pageable);
        }

        return repository.findAllByOrderByFechaHoraDesc(pageable);
    }

    public long contarConsultas() {
        return repository.count();
    }
}