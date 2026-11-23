package daw2.dwes.morty1.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter @Setter @NoArgsConstructor
public class CharacterDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @NotBlank(message = "El estado es obligatorio")
    private String status;

    @NotBlank(message = "La especie es obligatoria")
    private String species;

    @NotBlank(message = "El tipo es obligatorio")
    private String type;

    @NotBlank(message = "El género es obligatorio")
    @Pattern(regexp = "Male|Female|Genderless|unknown",
            message = "El género debe ser Male, Female, Genderless o unknown")
    private String gender;

    private String image;

    @NotNull(message = "El peso es obligatorio")
    @DecimalMin(value = "0", inclusive = false, message = "El peso debe ser mayor que 0")
    @DecimalMax(value = "1000000", inclusive = false, message = "El peso debe ser menor que 1000000")
    private Float weight;

    @NotNull(message = "La altura es obligatoria")
    @DecimalMin(value = "0", inclusive = false, message = "La altura debe ser mayor que 0")
    @DecimalMax(value = "1000000", inclusive = false, message = "La altura debe ser menor que 1000000")
    private Float height;

    @NotNull(message = "Debe seleccionar una localización")
    @Positive(message = "La localización debe ser un número positivo")
    private Long locationId;

    @Size(min = 1, message = "El personaje debe aparecer al menos en un episodio")
    private List<Long> episodeIds = new ArrayList<>();
}
