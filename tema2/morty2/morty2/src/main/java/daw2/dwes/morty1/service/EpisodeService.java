package daw2.dwes.morty1.service;

import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.repository.EpisodeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EpisodeService {
    private final EpisodeRepository repository;

    public EpisodeService(EpisodeRepository repository) {
        this.repository = repository;
    }

    public List<Episode> findAll() {
        return repository.findAfter(LocalDate.of(2015, 12, 31));
    }

    public List<Episode> findAllEpisodes() {
        return repository.findAll();
    }

    public List<Episode> findAllById(List<Long> ids) {
        return repository.findAllById(ids);
    }

    public Episode findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Episode save(Episode episode) {
        return repository.save(episode);
    }

    public Long countEpisodes() {
        return repository.countEpisodes();
    }
}

