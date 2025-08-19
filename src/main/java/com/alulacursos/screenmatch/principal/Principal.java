package com.alulacursos.screenmatch.principal;

import com.alulacursos.screenmatch.model.DatosEpisodio;
import com.alulacursos.screenmatch.model.DatosSerie;
import com.alulacursos.screenmatch.model.DatosTemporadas;
import com.alulacursos.screenmatch.service.ConsumoAPI;
import com.alulacursos.screenmatch.service.ConvierteDatos;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoApi = new ConsumoAPI();
    private final String URL_BASE = "https://www.omdbapi.com/?t=";
    private final String API_KEY = "&apikey=348560d";
    private ConvierteDatos conversor = new ConvierteDatos();

    public void mostrarMenu(){
        System.out.println("Busque su serie favorita: ");
        var nombreSerie = teclado.nextLine();
        var json = consumoApi.obtenerDatos(URL_BASE+nombreSerie.replace(" ", "+")+API_KEY);
        var datos = conversor.obtenerDatos(json, DatosSerie.class);
        System.out.println(datos);

        //busca los datos de las temporadas
        List<DatosTemporadas> temporadas = new ArrayList<>();
        for (int i = 1; i <= datos.totalDeTemporadas() ; i++) {
            json = consumoApi.obtenerDatos(URL_BASE + nombreSerie.replace(" ", "+") + "&Season=" + i + API_KEY);
            var datosTemporadas = conversor.obtenerDatos(json, DatosTemporadas.class);
            temporadas.add(datosTemporadas);
        }
        //temporadas.forEach(System.out::println);

        //mostrar solo titulo de episodios
        //for (int i = 0; i < datos.totalDeTemporadas(); i++) {
          //  List<DatosEpisodio> episodiosTemporadas = temporadas.get(i).episodios();
            //for (int j = 0; j < episodiosTemporadas.size(); j++) {
              //  System.out.println(episodiosTemporadas.get(j).titulo());
           // }
        //}
        temporadas.forEach(t -> t.episodios().forEach(e -> System.out.println(e.titulo())));

        //convertir la informacion a una lista del tipo DatosEpisodios
        List<DatosEpisodio> datosEpisodios = temporadas.stream()
                .flatMap(t -> t.episodios().stream())
                .collect(Collectors.toList());

        //top 5 mejores episodios
        System.out.println("Top 5 mejores episodios: ");
        datosEpisodios.stream()
                .filter(e -> !e.evaluacion().equalsIgnoreCase("N/A"))
                .sorted(Comparator.comparing(DatosEpisodio::evaluacion).reversed())
                .limit(5)
                .forEach(System.out::println);
    }
}
