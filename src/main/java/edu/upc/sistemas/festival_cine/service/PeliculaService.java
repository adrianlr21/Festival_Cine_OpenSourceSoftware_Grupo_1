package edu.upc.sistemas.festival_cine.service;

import edu.upc.sistemas.festival_cine.entity.Pelicula;
import edu.upc.sistemas.festival_cine.entity.Sala;
import edu.upc.sistemas.festival_cine.repository.PeliculaRepository;
import edu.upc.sistemas.festival_cine.repository.SalaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional
public class PeliculaService {

    private final PeliculaRepository peliculaRepository;
    private final SalaRepository salaRepository;

    public PeliculaService(PeliculaRepository peliculaRepository,
                           SalaRepository salaRepository) {
        this.peliculaRepository = peliculaRepository;
        this.salaRepository = salaRepository;
    }

    public void registrarPelicula(Pelicula pelicula) {

        Sala sala = pelicula.getSala();

        List<Pelicula> peliculasExistentes =
                peliculaRepository.findBySalaId(sala.getId());

        LocalTime inicio =
                pelicula.getHoraProyeccion().toLocalTime();

        LocalTime fin =
                inicio.plusMinutes(
                        pelicula.getDuracionMinutos());

        if (inicio.isBefore(sala.getHoraApertura())) {
            throw new RuntimeException(
                    "La pelicula inicia antes de la apertura");
        }

        if (fin.isAfter(sala.getHoraCierre())) {
            throw new RuntimeException(
                    "La pelicula excede el horario de cierre");
        }

        for (Pelicula p : peliculasExistentes) {

            LocalDateTime inicioExistente =
                    p.getHoraProyeccion();

            LocalDateTime finExistente =
                    inicioExistente.plusMinutes(
                            p.getDuracionMinutos());

            LocalDateTime nuevoInicio =
                    pelicula.getHoraProyeccion();

            LocalDateTime nuevoFin =
                    nuevoInicio.plusMinutes(
                            pelicula.getDuracionMinutos());

            boolean conflicto =
                    nuevoInicio.isBefore(finExistente)
                            && nuevoFin.isAfter(inicioExistente);

            if (conflicto) {
                throw new RuntimeException(
                        "Conflicto con la pelicula: "
                                + p.getTitulo());
            }
        }

        peliculaRepository.save(pelicula);
    }

    public void listarProgramacion(String codigoSala) {

        List<Pelicula> peliculas =
                peliculaRepository
                        .findBySalaCodigoOrderByHoraProyeccionAsc(codigoSala);

        System.out.println("\nPROGRAMACION DE LA SALA " + codigoSala);

        for (Pelicula p : peliculas) {

            LocalDateTime fin =
                    p.getHoraProyeccion()
                            .plusMinutes(p.getDuracionMinutos());

            System.out.println("--------------------------------");
            System.out.println("Titulo: " + p.getTitulo());
            System.out.println("Director: " + p.getDirector());
            System.out.println("Inicio: " + p.getHoraProyeccion());
            System.out.println("Fin: " + fin);
        }
    }

    public double calcularOcupacion(Integer salaId) {

        Sala sala = salaRepository.findById(salaId)
                .orElseThrow(() ->
                        new RuntimeException("Sala no encontrada"));

        long minutosOperativos =
                Duration.between(
                                sala.getHoraApertura(),
                                sala.getHoraCierre())
                        .toMinutes();

        List<Pelicula> peliculas =
                peliculaRepository.findBySalaId(salaId);

        int minutosOcupados = 0;

        for (Pelicula p : peliculas) {
            minutosOcupados += p.getDuracionMinutos();
        }

        return (double) minutosOcupados
                / minutosOperativos * 100;
    }
}