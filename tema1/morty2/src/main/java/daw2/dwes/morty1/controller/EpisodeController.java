package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.service.EpisodeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;

@Controller
@RequestMapping("/episodes")
public class EpisodeController {
    private final EpisodeService service;

    public EpisodeController(EpisodeService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("episodes", service.findAll());
        return "episodes/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("episode", service.findById(id));
        return "episodes/detail";
    }

    @GetMapping("/create")
    public String create(Model model) {
        Episode episode = new Episode();
        episode.setName("Episodio de prueba");
        episode.setAirDate(LocalDate.of(2024, 1, 1));
        episode.setEpisodeCode("S99E01");
        service.save(episode);

        model.addAttribute("episodes", service.findAll());
        return "episodes/list";
    }

    @GetMapping("/count")
    public String count(Model model) {
        model.addAttribute("total", service.countEpisodes());
        return "episodes/count";
    }
}