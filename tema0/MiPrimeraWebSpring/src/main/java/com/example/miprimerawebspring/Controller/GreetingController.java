package com.example.miprimerawebspring.Controller;

import com.example.miprimerawebspring.Model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class GreetingController {
// Cuando accedamos a esta URL, accederemos a este controlador.http://127.0.0.1:8080/info
    @GetMapping("/greeting")
    public String userGreeting(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String username2, Model model) { // Nombre del controlador
        model.addAttribute("message", "Hola " + username);
        model.addAttribute("message2", "Hola "+ username2);
        return "user-greeting"; // Plantilla que utilizará este controlador
    }

    @GetMapping("/helloworld")
    public String greeting(
            @RequestParam(required = false) String username, Model model) {
        model.addAttribute("message", "Hola " + username);
        return "greeting";
    }
}