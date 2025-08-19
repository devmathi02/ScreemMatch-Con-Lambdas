package com.alulacursos.screenmatch;

import com.alulacursos.screenmatch.model.DatosEpisodio;
import com.alulacursos.screenmatch.model.DatosSerie;
import com.alulacursos.screenmatch.model.DatosTemporadas;
import com.alulacursos.screenmatch.principal.Principal;
import com.alulacursos.screenmatch.service.ConsumoAPI;
import com.alulacursos.screenmatch.service.ConvierteDatos;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.mostrarMenu();
	}
}
