package tn.esprit.tp_foyer.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AgenceRequestDTO {

    @NotBlank(message = "le nom est obligatoire")
    @Size(max = 100, message = "le nom ne doit pas dépasser 100 caractères")
    private String nom;

    @NotBlank(message = "la ville est obligatoire")
    @Size(max = 100, message = "la ville ne doit pas dépasser 100 caractères")
    private String ville;

    @NotBlank(message = "l'adresse est obligatoire")
    @Size(max = 255, message = "l'adresse ne doit pas dépasser 255 caractères")
    private String adresse;

    @NotBlank(message = "le téléphone est obligatoire")
    @Size(max = 20, message = "le téléphone ne doit pas dépasser 20 caractères")
    private String telephone;
}
