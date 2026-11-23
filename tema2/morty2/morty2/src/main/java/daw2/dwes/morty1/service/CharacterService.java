package daw2.dwes.morty1.service;

import daw2.dwes.morty1.model.CharacterSummary;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.repository.CharacterRepository;
import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.repository.LocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CharacterService {
    private final CharacterRepository repository;
    private final LocationRepository locationRepository;

    public CharacterService(CharacterRepository characterRepository,
                            LocationRepository locationRepository) {
        this.repository = characterRepository;
        this.locationRepository = locationRepository;
    }

    public List<Character> findAll() {
        return repository.findTallerThan(1.70f);
    }

    public Character findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public void deleteById(Long id) {
        Character character = repository.findById(id).orElse(null);
        if (character != null) {
            character.getEpisodes().clear();
            repository.delete(character);
        }
    }

    @Transactional
    public Character createCharacterWithLocation(Character character, Location location) {
        Location savedLocation = locationRepository.save(location);
        character.setLocation(savedLocation);
        return repository.save(character);
    }

    @Transactional
    public Character save(Character character) {
        return repository.save(character);
    }

    public List<Character> findAllCharacters() {
        return repository.findAll();
    }

    public List<CharacterSummary> findSummaries() {
        return repository.findCharacterSummaries();
    }
}


