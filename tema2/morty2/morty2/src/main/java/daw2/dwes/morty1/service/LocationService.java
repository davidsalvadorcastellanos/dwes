package daw2.dwes.morty1.service;

import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.repository.CharacterRepository;
import daw2.dwes.morty1.repository.LocationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LocationService {
    private final LocationRepository repository;
    private final CharacterRepository characterRepository;

    public LocationService(LocationRepository repository, CharacterRepository characterRepository) {
        this.repository = repository;
        this.characterRepository = characterRepository;
    }

    public List<Location> findAll() {
        return repository.findWithSpecies("Human");   // o Species.HUMAN
    }

    public List<Location> findAllLocations() {
        return repository.findAll();
    }

    public Location findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Location updateName(Long id, String newName) {
        Location location = repository.findById(id).orElse(null);
        if (location == null) {
            return null;
        }
        location.setName(newName);
        return repository.save(location);
    }

    public Location save(Location location) {
        return repository.save(location);
    }

    @Transactional
    public Location save(Location location, List<Long> characterIds) {
        if (location.getId() != null) {
            Location existing = repository.findById(location.getId()).orElse(null);
            if (existing != null) {
                for (Character c : existing.getCharacters()) {
                    c.setLocation(null);
                }
            }
        }
        Location saved = repository.save(location);
        for (Character c : characterRepository.findAllById(characterIds)) {
            c.setLocation(saved);
        }
        return saved;
    }
}
