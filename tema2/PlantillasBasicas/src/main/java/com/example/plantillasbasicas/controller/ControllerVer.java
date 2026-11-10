package com.example.plantillasbasicas.controller;

import com.example.plantillasbasicas.model.ListaPeliculas;
import com.example.plantillasbasicas.model.Pelicula;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ControllerVer {

    @GetMapping("/pelicula/{posicion}")
    public String ver(@PathVariable int posicion, Model model) {
        if (posicion < 0 || posicion >= ListaPeliculas.Datos.size()) {
            return "redirect:/";
        }
        Pelicula pelicula = ListaPeliculas.Datos.get(posicion);
        model.addAttribute("pelicula", pelicula);
        return "detalle";
    }
}