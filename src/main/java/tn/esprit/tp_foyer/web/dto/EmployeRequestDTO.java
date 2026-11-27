package tn.esprit.tp_foyer.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.tp_foyer.domain.RoleEmploye;

@Getter
@Setter
@NoArgsConstructor
public class EmployeRequestDTO {

    @NotBlank(message = "le nom est obligatoire")
    @Size(max = 50, message = "le nom ne doit pas dépasser 50 caractères")
    private String nom;

    @NotBlank(message = "le prénom est obligatoire")
    @Size(max = 50, message = "le prénom ne doit pas dépasser 50 caractères")
    private String prenom;

    @NotNull(message = "le rôle est obligatoire")
    private RoleEmploye role;

    @NotNull(message = "l'identifiant de l'agence est obligatoire")
    @Positive(message = "l'identifiant de l'agence doit être positif")
    private Long idAgence;
}
