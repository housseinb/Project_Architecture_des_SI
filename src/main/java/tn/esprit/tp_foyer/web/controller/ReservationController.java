package tn.esprit.tp_foyer.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tp_foyer.domain.Reservation;
import tn.esprit.tp_foyer.service.IReservationService;
import tn.esprit.tp_foyer.web.dto.ReservationDTO;
import tn.esprit.tp_foyer.web.dto.ReservationRequestDTO;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(name = "Réservations", description = "Gestion des réservations")
public class ReservationController {
    private final IReservationService reservationService;
    @GetMapping
    @Operation(summary = "Lister les réservations")
    public List<ReservationDTO> findAll() {
        return reservationService.findAll().stream().map(this::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une réservation")
    public ReservationDTO findById(@PathVariable Long id) {
        return toDto(reservationService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une réservation")
    public ReservationDTO create(@Valid @RequestBody ReservationRequestDTO dto) {
        return toDto(reservationService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une réservation")
    public ReservationDTO update(@PathVariable Long id,
                                 @Valid @RequestBody ReservationRequestDTO dto) {
        return toDto(reservationService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une réservation")
    public void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }

    private ReservationDTO toDto(Reservation reservation) {
        Long idVehicule = reservation.getVehicule() != null
                ? reservation.getVehicule().getIdVehicule()
                : null;
        Long idClient = reservation.getClient() != null
                ? reservation.getClient().getIdClient()
                : null;

        return new ReservationDTO(reservation.getIdReservation(), reservation.getDateDebut(),
                reservation.getDateFin(), reservation.getStatut(), idVehicule, idClient);
    }
}
