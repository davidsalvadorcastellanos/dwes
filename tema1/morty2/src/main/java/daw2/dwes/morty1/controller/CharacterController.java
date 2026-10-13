package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.model.Gender;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.service.CharacterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import daw2.dwes.morty1.model.Character;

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

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Model model) {
        service.deleteById(id);

        model.addAttribute("characters", service.findAll());
        return "characters/list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        Location location = new Location();
        location.setName("Nueva Localización");
        location.setType("Planet");
        location.setDimension("Dimension X-99");

        Character character = new Character();
        character.setName("Personaje de prueba");
        character.setStatus("Alive");
        character.setSpecies("Human");
        character.setType("Common");
        character.setGender(Gender.Male);
        character.setImage("https://rickandmortyapi.com/api/character/avatar/1.jpeg");
        character.setWeight(70.0f);
        character.setHeight(1.75f);

        service.createCharacterWithLocation(character, location);

        model.addAttribute("characters", service.findAll());
        return "characters/list";
    }

    @GetMapping("/summary")
    public String summary(Model model) {
        model.addAttribute("summaries", service.findSummaries());
        return "characters/summary";
    }
}

