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
    public Character save(Character form) {
        if (form.getId() == null) {
            form.setLocation(defaultLocation());
            return repository.save(form);
        }
        Character existing = repository.findById(form.getId()).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setName(form.getName());
        existing.setStatus(form.getStatus());
        existing.setSpecies(form.getSpecies());
        existing.setType(form.getType());
        existing.setGender(form.getGender());
        existing.setImage(form.getImage());
        existing.setWeight(form.getWeight());
        existing.setHeight(form.getHeight());
        return repository.save(existing);
    }

    private Location defaultLocation() {
        return locationRepository.findAll().stream().findFirst().orElseGet(() -> {
            Location location = new Location();
            location.setName("Unknown");
            location.setType("Unknown");
            location.setDimension("Unknown");
            return locationRepository.save(location);
        });
    }

    public List<CharacterSummary> findSummaries() {
        return repository.findCharacterSummaries();
    }
}


