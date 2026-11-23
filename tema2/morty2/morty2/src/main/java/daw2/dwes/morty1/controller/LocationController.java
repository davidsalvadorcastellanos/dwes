package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.dto.LocationDTO;
import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.service.CharacterService;
import daw2.dwes.morty1.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/locations")
public class LocationController {
    private final LocationService service;
    private final CharacterService characterService;

    public LocationController(LocationService service, CharacterService characterService) {
        this.service = service;
        this.characterService = characterService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("locations", service.findAll());
        return "locations/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("location", service.findById(id));
        return "locations/detail";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("location", new LocationDTO());
        model.addAttribute("characters", characterService.findAllCharacters());
        return "locations/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Location location = service.findById(id);
        if (location == null) {
            return "redirect:/locations";
        }
        LocationDTO dto = new LocationDTO();
        dto.setId(location.getId());
        dto.setName(location.getName());
        dto.setType(location.getType());
        dto.setDimension(location.getDimension());
        dto.setCharacterIds(location.getCharacters().stream().map(Character::getId).toList());

        model.addAttribute("location", dto);
        model.addAttribute("characters", characterService.findAllCharacters());
        return "locations/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("location") LocationDTO dto,
                       BindingResult result,
                       Model model) {
        if (result.hasErrors()) {
            model.addAttribute("characters", characterService.findAllCharacters());
            return "locations/form";
        }
        Location location = new Location();
        location.setId(dto.getId());
        location.setName(dto.getName());
        location.setType(dto.getType());
        location.setDimension(dto.getDimension());
        Location saved = service.save(location, dto.getCharacterIds());
        return "redirect:/locations/" + saved.getId();
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id, Model model) {
        Location updated = service.updateName(id, "Ubicación actualizada");

        model.addAttribute("location", updated);
        return "locations/detail";
    }
}
