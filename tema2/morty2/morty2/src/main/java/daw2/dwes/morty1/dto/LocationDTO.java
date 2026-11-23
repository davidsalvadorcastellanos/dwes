package daw2.dwes.morty1.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter @Setter @NoArgsConstructor
public class LocationDTO {

    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    private String type;

    private String dimension;

    private List<Long> characterIds = new ArrayList<>();
}
