package edu.upc.sistemas.festival_cine.repository;

import edu.upc.sistemas.festival_cine.entity.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PeliculaRepository extends JpaRepository<Pelicula, Integer> {

    List<Pelicula> findBySalaCodigoOrderByHoraProyeccionAsc(String codigo);

    List<Pelicula> findBySalaId(Integer salaId);

}