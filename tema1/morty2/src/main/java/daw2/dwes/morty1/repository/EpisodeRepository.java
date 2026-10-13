package daw2.dwes.morty1.repository;

import daw2.dwes.morty1.model.Episode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface EpisodeRepository extends JpaRepository<Episode, Long> {

    @Query("SELECT e FROM Episode e WHERE e.airDate > :date")
    List<Episode> findAfter(@Param("date") LocalDate date);

    @Query("SELECT COUNT(e) FROM Episode e")
    Long countEpisodes();
}