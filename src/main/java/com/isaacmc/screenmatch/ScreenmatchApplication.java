package com.isaacmc.screenmatch;

import com.isaacmc.screenmatch.modelo.DatosEpisodio;
import com.isaacmc.screenmatch.modelo.DatosSerie;
import com.isaacmc.screenmatch.modelo.DatosTemporada;
import com.isaacmc.screenmatch.principal.Principal;
import com.isaacmc.screenmatch.servicios.ConsumoAPI;
import com.isaacmc.screenmatch.servicios.ConvertirDatos;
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
//        var consumoApi = new ConsumoAPI();
//        var json = consumoApi.obtenerDatos("https://omdbapi.com/?t=game+of+thrones&apikey=4fc7c187");
//        System.out.println(json);
//        ConvertirDatos conversor = new ConvertirDatos();
//        var datos = conversor.obtenerDatos(json, DatosSerie.class);
//        System.out.println(datos);
//        json = consumoApi.obtenerDatos("https://omdbapi.com/?t=game+of+thrones&season=1&episode=1&apikey=4fc7c187");
//        var episodio = conversor.obtenerDatos(json, DatosEpisodio.class);
//        System.out.println(episodio);
//
//        List<DatosTemporada> temporadas = new ArrayList<>();
//        for (int i = 1; i <= datos.totalTemporadas(); i++) {
//            json = consumoApi.obtenerDatos("https://omdbapi.com/?t=game+of+thrones&season="+i+"&apikey=4fc7c187");
//            var datosTemporadas = conversor.obtenerDatos(json, DatosTemporada.class);
//            temporadas.add(datosTemporadas);
//        }
//        temporadas.forEach(System.out::println);

        Principal principal = new Principal();
        principal.mostrarMenu();
    }
}
