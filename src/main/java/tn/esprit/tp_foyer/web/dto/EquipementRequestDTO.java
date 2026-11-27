package tn.esprit.tp_foyer.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EquipementRequestDTO {

    @NotBlank(message = "le libellé est obligatoire")
    @Size(max = 100, message = "le libellé ne doit pas dépasser 100 caractères")
    private String libelle;
}
