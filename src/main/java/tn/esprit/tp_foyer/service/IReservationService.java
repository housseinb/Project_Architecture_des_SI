package tn.esprit.tp_foyer.service;

import tn.esprit.tp_foyer.domain.Reservation;
import tn.esprit.tp_foyer.web.dto.ReservationRequestDTO;
import java.util.List;

public interface IReservationService {
    Reservation create(Reservation reservation);
    Reservation create(ReservationRequestDTO dto);
    Reservation findById(Long id);
    List<Reservation> findAll();
    Reservation update(Long id, Reservation reservation);
    Reservation update(Long id, ReservationRequestDTO dto);
    void deleteById(Long id);
}
