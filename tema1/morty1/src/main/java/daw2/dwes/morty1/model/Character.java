package daw2.dwes.morty1.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "characters")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "character_name", nullable = false, length = 255)
    private String name;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "species", length = 100)
    private String species;

    @Column(name = "character_type", length = 100)
    private String type;

    @Column(name = "gender", length = 50)
    private String gender;

    @Column(name = "image_url", length = 255)
    private String imageURL;

    @Column(name = "weight")
    private Double weight;

    @Column(name = "height")
    private Double height;
}