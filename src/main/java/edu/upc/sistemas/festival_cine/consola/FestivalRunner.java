package edu.upc.sistemas.festival_cine.consola;

import edu.upc.sistemas.festival_cine.entity.Pelicula;
import edu.upc.sistemas.festival_cine.entity.Sala;
import edu.upc.sistemas.festival_cine.repository.SalaRepository;
import edu.upc.sistemas.festival_cine.service.PeliculaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Component
public class FestivalRunner implements CommandLineRunner {

    private final SalaRepository salaRepository;
    private final PeliculaService peliculaService;

    public FestivalRunner(SalaRepository salaRepository,
                          PeliculaService peliculaService) {
        this.salaRepository = salaRepository;
        this.peliculaService = peliculaService;
    }

    @Override
    public void run(String... args) {

        Sala sala = new Sala();
        sala.setCodigo("SALA-A1");
        sala.setCapacidad(150);
        sala.setTipoPantalla("IMAX");
        sala.setHoraApertura(LocalTime.of(8, 0));
        sala.setHoraCierre(LocalTime.of(22, 0));

        salaRepository.save(sala);

        System.out.println("Sala registrada");

        //PELICULA 1
        Pelicula spiderman = new Pelicula();
        spiderman.setTitulo("Spider-man: No Way Home");
        spiderman.setDirector("Jon Watts");
        spiderman.setDuracionMinutos(148);
        spiderman.setGenero("Acción");
        spiderman.setAnioEstreno(2022);
        spiderman.setPaisOrigen("USA");
        spiderman.setHoraProyeccion(
                LocalDateTime.of(2026, 1, 10, 15, 0));
        spiderman.setSala(sala);

        peliculaService.registrarPelicula(spiderman);

        System.out.println("Spider-man: No Way Home fue registrada");

        //PELICULA 2
        Pelicula oppenheimer = new Pelicula();
        oppenheimer.setTitulo("Oppenheimer");
        oppenheimer.setDirector("Christopher Nolan");
        oppenheimer.setDuracionMinutos(180);
        oppenheimer.setGenero("Drama");
        oppenheimer.setAnioEstreno(2023);
        oppenheimer.setPaisOrigen("USA");
        oppenheimer.setHoraProyeccion(
                LocalDateTime.of(2026, 1, 10, 18, 0));
        oppenheimer.setSala(sala);

        peliculaService.registrarPelicula(oppenheimer);

        System.out.println("Oppenheimer fue registrada");

        //PELICULA 3
        Pelicula chavin = new Pelicula();

        chavin.setTitulo("Chavín de Huántar: El rescate del siglo");
        chavin.setDirector("Diego de León");
        chavin.setDuracionMinutos(95);
        chavin.setGenero("Drama");
        chavin.setAnioEstreno(2025);
        chavin.setPaisOrigen("Peru");

        chavin.setHoraProyeccion(
                LocalDateTime.of(2026, 1, 10, 8, 30));
        chavin.setSala(sala);

        peliculaService.registrarPelicula(chavin);

        System.out.println("Chavín de Huántar fue registrada");

        peliculaService.listarProgramacion("SALA-A1");

        //OCUPACION
        System.out.println(
                "Ocupacion: "
                        + peliculaService.calcularOcupacion(sala.getId())
                        + "%");
    }
}