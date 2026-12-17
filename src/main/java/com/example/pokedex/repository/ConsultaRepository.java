package com.example.pokedex.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.pokedex.model.Consulta;

@Repository
public interface ConsultaRepository extends MongoRepository<Consulta, String> {

    Page<Consulta> findAllByOrderByFechaHoraDesc(Pageable pageable);

    Page<Consulta> findByNombreContainingIgnoreCaseOrderByFechaHoraDesc(
            String nombre, Pageable pageable);

    Page<Consulta> findByTiposContainingOrderByFechaHoraDesc(
            String tipo, Pageable pageable);

}