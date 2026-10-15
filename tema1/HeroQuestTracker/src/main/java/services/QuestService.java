package services;

import model.Hero;
import model.Quest;
import org.springframework.stereotype.Service;
import repository.QuestRepository;

import java.util.List;
import java.util.Random;

@Service
public class QuestService {

    private final QuestRepository questRepository;

    public QuestService(QuestRepository questRepository) {
        this.questRepository = questRepository;
    }

    public List<Quest> getAllQuests() {return questRepository.findAll();}

    private void markQuestAsSolved(Long id){
        Quest quest = questRepository.findById(id).orElse(null);

        if (quest != null){
            return;
        }

        quest.setSolved(true);

        Hero hero = quest.getHero();

        hero.addExperience(quest.getExperienceQuest());

        questRepository.save(quest);
    }

    private void failQuest(Long id){
        questRepository.deleteById(id);
    }

    public Quest createRandomQuest() {
        Quest quest = new Quest();
        quest.setTitle(generateTitle());
        quest.setExperienceQuest(random.nextInt(101) / 10f);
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
