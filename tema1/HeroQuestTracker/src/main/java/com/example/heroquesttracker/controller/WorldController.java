package com.example.heroquesttracker.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.heroquesttracker.services.HeroService;
import com.example.heroquesttracker.services.QuestService;

@Controller
@RequestMapping("/controller")
public class WorldController {

    private final HeroService heroService;
    private final QuestService questService;

    public WorldController(HeroService heroService, QuestService questService) {
        this.heroService = heroService;
        this.questService = questService;
    }

    @GetMapping("/heroes/initialize")
    public String initializedHeroes(Model model){
        heroService.initializeHeroes();
        model.addAttribute("heroes", heroService.getAllHeroes());
        return "heroes-list";
    }

    @GetMapping("/heroes/list")
    public String heroesList(Model model){
        model.addAttribute("heroes", heroService.getAllHeroes());
        return "heroes-list";
    }

    @GetMapping("/heroes/{name}")
    public String heroes(@PathVariable String name, Model model){
        model.addAttribute("hero",  heroService.getHero(name));
        return "heroes-detail";
    }

    @GetMapping("/quests")
    public String listQuests(Model model) {
        model.addAttribute("quests", questService.getAllQuests());
        return "quests-list";
    }

    @GetMapping("/quest/new")
    public String questNew(Model model){
        questService.createRandomQuest(heroService.getRandomHero());
        model.addAttribute("quests", questService.getAllQuests());
        return "quests-list";
    }

    @GetMapping("/quest/list")
    public String questList(Model model){
        model.addAttribute("quests", questService.getAllQuests());
        return "quests-list";
    }

    @GetMapping("/quest/solve/{id}")
    public String solve(@PathVariable Long id){
        questService.markQuestAsSolved(id);
        return "redirect:/controller/quests";
    }

    @GetMapping("/quest/fail/{id}")
    public String fail(@PathVariable Long id){
        questService.failQuest(id);
        return "redirect:/controller/quests";
    }
}
