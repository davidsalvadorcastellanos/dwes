package com.example.heroquesttracker.services;

import com.example.heroquesttracker.model.Hero;
import com.example.heroquesttracker.model.Quest;
import com.example.heroquesttracker.repository.HeroRepository;
import org.springframework.stereotype.Service;
import com.example.heroquesttracker.repository.QuestRepository;

import java.util.List;
import java.util.Random;

@Service
public class QuestService {

    private final QuestRepository questRepository;
    private final HeroService heroService;
    private final HeroRepository heroRepository;

    public QuestService(QuestRepository questRepository, HeroService heroService, HeroRepository heroRepository) {
        this.questRepository = questRepository;
        this.heroService = heroService;
        this.heroRepository = heroRepository;
    }

    public List<Quest> getAllQuests() {return questRepository.findAll();}

    public void markQuestAsSolved(Long id){
        Quest quest = questRepository.findById(id).orElse(null);

        if (Boolean.TRUE.equals(quest.getSolved())) {
            return;
        }

        quest.setSolved(true);

        Hero hero = quest.getHero();

        hero.addExperience(quest.getExperienceQuest());

        questRepository.save(quest);
    }

    public void failQuest(Long id){
        questRepository.deleteById(id);
    }

    public Quest createRandomQuest(Hero hero) {
        Quest quest = new Quest();
        quest.setTitle(generateTitle());
        quest.setSolved(false);
        quest.setExperienceQuest(random.nextInt(101) / 10f);
        quest.setHero(hero);
        return questRepository.save(quest);
    }

    private static final List adjectives = List.of( "Lost", "Forbidden", "Ancient", "Cursed",
            "Hidden", "Glorious", "Frozen", "Burning" );
    private static final List nouns = List.of( "Temple", "Blade", "Forest", "Scroll", "Beast",
            "Crown", "Crypt", "Dragon" );
    private static final List actions = List.of( "Rescue", "Defeat", "Recover", "Explore",
            "Protect", "Destroy", "Uncover", "Seal" );

    private static final Random random = new Random();

    private static String generateTitle() {
        String adjective = adjectives.get(random.nextInt(adjectives.size())).toString();
        String noun = nouns.get(random.nextInt(nouns.size())).toString();
        String action = actions.get(random.nextInt(actions.size())).toString();
        return action + " the " + adjective + " " + noun;
    }
}
