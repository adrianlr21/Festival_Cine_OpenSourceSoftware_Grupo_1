package edu.upc.sistemas.festival_cine.repository;

import edu.upc.sistemas.festival_cine.entity.Sala;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SalaRepository extends JpaRepository<Sala, Integer> {

    Optional<Sala> findByCodigo(String codigo);

}