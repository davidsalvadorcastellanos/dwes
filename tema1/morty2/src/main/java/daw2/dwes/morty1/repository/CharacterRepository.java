package daw2.dwes.morty1.repository;

import daw2.dwes.morty1.model.CharacterSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import daw2.dwes.morty1.model.Character;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CharacterRepository extends JpaRepository<Character, Long> {
    // Aquí puedes añadir consultas personalizadas si lo necesitas, por defecto se crean
    //
    @Query("SELECT c FROM Character c WHERE c.height > :height")
    List<Character> findTallerThan(@Param("height") Float height);

    @Query("""
       SELECT c.name AS characterName,
              l.name AS locationName,
              COUNT(e) AS episodeCount
       FROM Character c
       LEFT JOIN c.location l
       LEFT JOIN c.episodes e
       GROUP BY c.id, c.name, l.name
       """)
    List<CharacterSummary> findCharacterSummaries();
}

