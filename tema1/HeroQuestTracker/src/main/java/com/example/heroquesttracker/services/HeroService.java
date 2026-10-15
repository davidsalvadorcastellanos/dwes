package com.example.heroquesttracker.services;

import com.example.heroquesttracker.model.Hero;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener;
import org.springframework.stereotype.Service;
import com.example.heroquesttracker.repository.HeroRepository;

import java.util.List;
import java.util.Random;

@Service
public class HeroService {
    private final HeroRepository heroRepository;

    public HeroService(HeroRepository heroRepository) {
        this.heroRepository = heroRepository;
    }

    public void initializeHeroes() {
        if (heroRepository.count() > 0) {
            return;
        }

        Hero harry = new Hero("Harry Potter", "Mago", 15, 8500f);
        Hero hermione = new Hero("Hermione Granger", "Bruja", 18, 9200f);
        Hero ron = new Hero("Ron Weasley", "Mago", 12, 5400f);
        Hero dumbledore = new Hero("Albus Dumbledore", "Director", 30, 15000f);
        Hero snape = new Hero("Severus Snape", "Pocionista", 25, 12000f);

        heroRepository.save(harry);
        heroRepository.save(hermione);
        heroRepository.save(ron);
        heroRepository.save(dumbledore);
        heroRepository.save(snape);
    }

    public List<Hero> getAllHeroes() {return heroRepository.findAll();}

    public Hero getHero(String name){return heroRepository.findById(name).orElse(null);}

    public void addExperience(Hero hero, Float experience){
        hero.addExperience(experience);
        heroRepository.save(hero);
    }

    public Hero getRandomHero() {
        List<Hero> heroes = heroRepository.findAll();
        return heroes.get(new Random().nextInt(heroes.size()));
    }
}
