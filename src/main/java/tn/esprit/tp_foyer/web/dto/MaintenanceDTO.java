package tn.esprit.tp_foyer.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceDTO {

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private Long idMaintenance;

    @NotNull(message = "la date de début est obligatoire")
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @NotBlank(message = "la description est obligatoire")
    @Size(min = 5, max = 500, message = "la description doit contenir entre 5 et 500")
    private String description;

    @NotNull(message = "identifiant du véhicule est obligatoire")
    @Positive(message = "identifiant du véhicule doit être positif")
    private Long idVehicule;

    @Schema(accessMode = Schema.AccessMode.READ_ONLY)
    private String immatriculationVehicule;

    @Schema(hidden = true)
    @AssertTrue(message = "la date de fin ne peut pas être antérieure à la date de début")
    public boolean isPeriodeValide() {
        return dateFin == null || dateDebut == null || !dateFin.isBefore(dateDebut);
    }
}
