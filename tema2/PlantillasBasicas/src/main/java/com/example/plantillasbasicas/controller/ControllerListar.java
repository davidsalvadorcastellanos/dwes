package com.example.plantillasbasicas.controller;

import com.example.plantillasbasicas.model.ListaPeliculas;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ControllerListar {
    @GetMapping("/peliculas")
    public String listado(Model model){
        model.addAttribute("peliculas", ListaPeliculas.Datos);
        return "listado";
    }
}
