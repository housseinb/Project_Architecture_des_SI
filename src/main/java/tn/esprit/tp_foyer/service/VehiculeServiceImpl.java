package tn.esprit.tp_foyer.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tp_foyer.domain.Agence;
import tn.esprit.tp_foyer.domain.Vehicule;
import tn.esprit.tp_foyer.exception.ResourceNotFoundException;
import tn.esprit.tp_foyer.domain.Equipement;
import tn.esprit.tp_foyer.repository.IAgenceRepository;
import tn.esprit.tp_foyer.repository.IContratRepository;
import tn.esprit.tp_foyer.repository.IEquipementRepository;
import tn.esprit.tp_foyer.repository.IMaintenanceRepository;
import tn.esprit.tp_foyer.web.dto.VehiculeEquipementDTO;
import tn.esprit.tp_foyer.web.dto.VehiculeRechercheDTO;
import tn.esprit.tp_foyer.web.dto.VehiculeRequestDTO;
import tn.esprit.tp_foyer.repository.IVehiculeRepository;
import tn.esprit.tp_foyer.web.mapper.IMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IContratRepository contratRepository;
    private final IEquipementRepository equipementRepository;
    private final IMaintenanceRepository maintenanceRepository;
    private final IMapper mapper;

    @Override
    public Vehicule create(Vehicule vehicule) {
        if (vehicule.getIdVehicule() != null) {
            throw new IllegalArgumentException("Un nouveau véhicule ne doit pas avoir d'identifiant");
        }
        validate(vehicule);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule create(VehiculeRequestDTO dto) {
        return create(toEntity(dto));
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule", id));
    }

    @Override
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Override
    public List<VehiculeRechercheDTO> findVehiculesByIdContrat(Long idContrat) {
        if (!contratRepository.existsById(idContrat)) {
            throw new ResourceNotFoundException("Contrat", idContrat);
        }
        return vehiculeRepository.findVehiculesByIdContrat(idContrat);
    }

    @Override
    public List<VehiculeRechercheDTO> findVehiculesByIdMaintenance(Long idMaintenance) {
        if (!maintenanceRepository.existsById(idMaintenance)) {
            throw new ResourceNotFoundException("Maintenance", idMaintenance);
        }
        return vehiculeRepository.findVehiculesByIdMaintenance(idMaintenance);
    }

    @Override
    public List<VehiculeRechercheDTO> findVehiculesByIdMaintenanceSql(Long idMaintenance) {
        if (!maintenanceRepository.existsById(idMaintenance)) {
            throw new ResourceNotFoundException("Maintenance", idMaintenance);
        }

        return vehiculeRepository.findVehiculesByIdMaintenanceSql(idMaintenance)
                .stream()
                .map(this::toRechercheDto)
                .toList();
    }

    @Override
    public Vehicule update(Long id, Vehicule vehicule) {
        validate(vehicule);
        Vehicule existing = findById(id);
        existing.setImmatriculation(vehicule.getImmatriculation());
        existing.setMarque(vehicule.getMarque());
        existing.setModele(vehicule.getModele());
        existing.setCategorie(vehicule.getCategorie());
        existing.setTarifJournalier(vehicule.getTarifJournalier());
        existing.setStatut(vehicule.getStatut());
        existing.setAgence(vehicule.getAgence());
        return vehiculeRepository.save(existing);
    }

    @Override
    public Vehicule update(Long id, VehiculeRequestDTO dto) {
        return update(id, toEntity(dto));
    }

    @Override
    public Vehicule affecterVehiculeAAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = findById(idVehicule);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));

        agence.ajouterVehicule(vehicule);
        return vehiculeRepository.save(vehicule);
    }
    @Override
    @Transactional
    public VehiculeEquipementDTO affecterEquipementAVehicule(VehiculeEquipementDTO dto) {
        Vehicule vehicule = findById(dto.getIdVehicule());
        Equipement equipement = equipementRepository.findById(dto.getIdEquipement())
                .orElseThrow(() -> new ResourceNotFoundException("Équipement", dto.getIdEquipement()));
        vehicule.getEquipements().add(equipement);
        Vehicule saved = vehiculeRepository.save(vehicule);
        return mapper.toDto(saved, equipement);
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Véhicule", id);
        }
        vehiculeRepository.deleteById(id);
    }

    private void validate(Vehicule vehicule) {
        if (vehicule.getTarifJournalier() == null || vehicule.getTarifJournalier().signum() < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne peut pas être négatif");
        }
    }

    private Vehicule toEntity(VehiculeRequestDTO dto) {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(dto.getImmatriculation());
        vehicule.setMarque(dto.getMarque());
        vehicule.setModele(dto.getModele());
        vehicule.setCategorie(dto.getCategorie());
        vehicule.setTarifJournalier(dto.getTarifJournalier());
        vehicule.setStatut(dto.getStatut());

        if (dto.getIdAgence() != null) {
            Agence agence = agenceRepository.findById(dto.getIdAgence())
                    .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.getIdAgence()));
            vehicule.setAgence(agence);
        }

        return vehicule;
    }

    private VehiculeRechercheDTO toRechercheDto(Vehicule vehicule) {
        return new VehiculeRechercheDTO(
                vehicule.getIdVehicule(),
                vehicule.getImmatriculation(),
                vehicule.getMarque(),
                vehicule.getModele(),
                vehicule.getCategorie(),
                vehicule.getTarifJournalier(),
                vehicule.getStatut());
    }
}
