package com.example.plantillasbasicas.controller;

import com.example.plantillasbasicas.model.ListaPeliculas;
import com.example.plantillasbasicas.model.Pelicula;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;

@Controller
public class ControllerInicializar {
    @GetMapping("/inicializar")
    public String inicializar() {
        ListaPeliculas.Datos.clear();

        ListaPeliculas.Datos.add(new Pelicula("El padrino", "Drama", 9.2f,
                "https://www.imdb.com/title/tt0068646/",
                "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Ftse1.mm.bing.net%2Fth%2Fid%2FOIP.U21gwtfvtn3N6-GhMepaCwHaKC%3Fpid%3DApi&f=1&ipt=2ae19b26fda829aee8dcce0022a7cc2bd3b17c0104c2cadf647a129d29df2b0c&ipo=images.jpg",
                LocalDate.of(1972, 3, 24)));
        ListaPeliculas.Datos.add(new Pelicula("Origen", "Ciencia ficción", 8.8f,
                "https://www.imdb.com/title/tt1375666/",
                "https://external-content.duckduckgo.com/iu/?u=https%3A%2F%2Ftse3.mm.bing.net%2Fth%2Fid%2FOIP.lgZSZI3BEA_PXvQRNP7cHAHaK9%3Fr%3D0%26pid%3DApi&f=1&ipt=f50d222479b133a1c3d6ea5c7cc726b157cc2f30efabcad82b69efbf92f20281&ipo=images.jpg",
                LocalDate.of(2010, 7, 16)));

        return "redirect:/peliculas";
    }
}
