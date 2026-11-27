package tn.esprit.tp_foyer.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tp_foyer.domain.Contrat;
import tn.esprit.tp_foyer.domain.Reservation;
import tn.esprit.tp_foyer.exception.ResourceNotFoundException;
import tn.esprit.tp_foyer.repository.IContratRepository;
import tn.esprit.tp_foyer.repository.IReservationRepository;
import tn.esprit.tp_foyer.repository.IVehiculeRepository;
import tn.esprit.tp_foyer.web.dto.ContratRechercheDTO;
import tn.esprit.tp_foyer.web.dto.ContratRequestDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IReservationRepository reservationRepository;

    @Override
    public Contrat create(Contrat contrat) {
        if (contrat.getIdContrat() != null) {
            throw new IllegalArgumentException("Un nouveau contrat ne doit pas avoir d'identifiant");
        }
        validate(contrat);
        contrat.getPaiements().forEach(paiement -> paiement.setContrat(contrat));
        return contratRepository.save(contrat);
    }

    @Override
    public Contrat create(ContratRequestDTO dto) {
        return create(toEntity(dto));
    }

    @Override
    public Contrat findById(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
    }

    @Override
    public List<Contrat> findAll() {
        return contratRepository.findAll();
    }

    @Override
    public List<ContratRechercheDTO> findContratsByIdVehicule(Long idVehicule) {
        if (!vehiculeRepository.existsById(idVehicule)) {
            throw new ResourceNotFoundException("Véhicule", idVehicule);
        }
        return contratRepository.findContratsByIdVehicule(idVehicule);
    }

    @Override
    public Contrat update(Long id, Contrat contrat) {
        validate(contrat);
        Contrat existing = findById(id);
        existing.setDateSignature(contrat.getDateSignature());
        existing.setMontantTotal(contrat.getMontantTotal());
        existing.setValide(contrat.isValide());
        existing.setReservation(contrat.getReservation());
        return contratRepository.save(existing);
    }

    @Override
    public Contrat update(Long id, ContratRequestDTO dto) {
        return update(id, toEntity(dto));
    }

    @Override
    public void deleteById(Long id) {
        if (!contratRepository.existsById(id)) {
            throw new ResourceNotFoundException("Contrat", id);
        }
        contratRepository.deleteById(id);
    }

    private void validate(Contrat contrat) {
        if (contrat.getMontantTotal() == null || contrat.getMontantTotal().signum() < 0) {
            throw new IllegalArgumentException("Le montant total ne peut pas être négatif");
        }
    }

    private Contrat toEntity(ContratRequestDTO dto) {
        Reservation reservation = reservationRepository.findById(dto.getIdReservation())
                .orElseThrow(() -> new ResourceNotFoundException("Réservation", dto.getIdReservation()));

        Contrat contrat = new Contrat();
        contrat.setDateSignature(dto.getDateSignature());
        contrat.setMontantTotal(dto.getMontantTotal());
        contrat.setValide(dto.isValide());
        contrat.setReservation(reservation);
        return contrat;
    }
}
