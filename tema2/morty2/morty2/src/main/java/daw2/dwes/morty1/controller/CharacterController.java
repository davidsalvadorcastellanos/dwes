package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Gender;
import daw2.dwes.morty1.service.CharacterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/characters")
public class CharacterController {
    private final CharacterService service;

    public CharacterController(CharacterService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("characters", service.findAll());
        return "characters/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("character", service.findById(id));
        return "characters/detail";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("character", new Character());
        model.addAttribute("genders", Gender.values());
        return "characters/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Character character = service.findById(id);
        if (character == null) {
            return "redirect:/characters";
        }
        model.addAttribute("character", character);
        model.addAttribute("genders", Gender.values());
        return "characters/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("character") Character character) {
        service.save(character);
        return "redirect:/characters";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/characters";
    }

    @GetMapping("/summary")
    public String summary(Model model) {
        model.addAttribute("summaries", service.findSummaries());
        return "characters/summary";
    }
}
