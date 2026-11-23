package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.dto.CharacterDTO;
import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.model.Gender;
import daw2.dwes.morty1.service.CharacterService;
import daw2.dwes.morty1.service.EpisodeService;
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
@RequestMapping("/characters")
public class CharacterController {
    private final CharacterService service;
    private final LocationService locationService;
    private final EpisodeService episodeService;

    public CharacterController(CharacterService service,
                               LocationService locationService,
                               EpisodeService episodeService) {
        this.service = service;
        this.locationService = locationService;
        this.episodeService = episodeService;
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
        model.addAttribute("character", new CharacterDTO());
        model.addAttribute("genders", Gender.values());
        model.addAttribute("locations", locationService.findAllLocations());
        model.addAttribute("episodes", episodeService.findAllEpisodes());
        return "characters/form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Character character = service.findById(id);
        if (character == null) {
            return "redirect:/characters";
        }
        CharacterDTO dto = new CharacterDTO();
        dto.setId(character.getId());
        dto.setName(character.getName());
        dto.setStatus(character.getStatus());
        dto.setSpecies(character.getSpecies());
        dto.setType(character.getType());
        dto.setGender(character.getGender() == null ? null : character.getGender().name());
        dto.setImage(character.getImage());
        dto.setWeight(character.getWeight());
        dto.setHeight(character.getHeight());
        dto.setLocationId(character.getLocation() == null ? null : character.getLocation().getId());
        dto.setEpisodeIds(character.getEpisodes().stream().map(Episode::getId).toList());

        model.addAttribute("character", dto);
        model.addAttribute("genders", Gender.values());
        model.addAttribute("locations", locationService.findAllLocations());
        model.addAttribute("episodes", episodeService.findAllEpisodes());
        return "characters/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("character") CharacterDTO dto,
                       BindingResult result,
                       Model model) {
        if (result.hasErrors()) {
            model.addAttribute("genders", Gender.values());
            model.addAttribute("locations", locationService.findAllLocations());
            model.addAttribute("episodes", episodeService.findAllEpisodes());
            return "characters/form";
        }
        Character character = new Character();
        character.setId(dto.getId());
        character.setName(dto.getName());
        character.setStatus(dto.getStatus());
        character.setSpecies(dto.getSpecies());
        character.setType(dto.getType());
        character.setGender(Gender.valueOf(dto.getGender()));
        character.setImage(dto.getImage());
        character.setWeight(dto.getWeight());
        character.setHeight(dto.getHeight());
        character.setLocation(locationService.findById(dto.getLocationId()));
        character.setEpisodes(episodeService.findAllById(dto.getEpisodeIds()));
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
