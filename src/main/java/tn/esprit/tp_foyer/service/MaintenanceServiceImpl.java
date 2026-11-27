package tn.esprit.tp_foyer.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tp_foyer.domain.Maintenance;
import tn.esprit.tp_foyer.exception.ResourceNotFoundException;
import tn.esprit.tp_foyer.domain.Vehicule;
import tn.esprit.tp_foyer.repository.IMaintenanceRepository;
import tn.esprit.tp_foyer.repository.IVehiculeRepository;
import tn.esprit.tp_foyer.web.dto.MaintenanceDTO;
import tn.esprit.tp_foyer.web.dto.MaintenanceRechercheDTO;
import tn.esprit.tp_foyer.web.mapper.IMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IMapper mapper;

    @Override
    public Maintenance create(Maintenance maintenance) {
        if (maintenance.getIdMaintenance() != null) {
            throw new IllegalArgumentException("Une nouvelle maintenance ne doit pas avoir d'identifiant");
        }
        validate(maintenance);
        return maintenanceRepository.save(maintenance);
    }

    @Override
    public Maintenance findById(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", id));
    }

    @Override
    public List<Maintenance> findAll() {
        return maintenanceRepository.findAll();
    }

    @Override
    public List<MaintenanceRechercheDTO> findMaintenancesByIdVehicule(Long idVehicule) {
        if (!vehiculeRepository.existsById(idVehicule)) {
            throw new ResourceNotFoundException("Véhicule", idVehicule);
        }
        return maintenanceRepository.findMaintenancesByIdVehicule(idVehicule);
    }

    @Override
    public Maintenance update(Long id, Maintenance maintenance) {
        validate(maintenance);
        Maintenance existing = findById(id);
        existing.setDateDebut(maintenance.getDateDebut());
        existing.setDateFin(maintenance.getDateFin());
        existing.setDescription(maintenance.getDescription());
        existing.setVehicule(maintenance.getVehicule());
        return maintenanceRepository.save(existing);
    }

    @Override
    public Maintenance update(Long id, MaintenanceDTO dto) {
        Maintenance maintenance = toEntity(dto);
        return update(id, maintenance);
    }

    @Override
    @Transactional
    public MaintenanceDTO affecterMaintenanceAVehicule(MaintenanceDTO dto) {
        Maintenance maintenance = toEntity(dto);
        return mapper.toDto(maintenanceRepository.save(maintenance));
    }

    @Override
    public void deleteById(Long id) {
        if (!maintenanceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Maintenance", id);
        }
        maintenanceRepository.deleteById(id);
    }

    private void validate(Maintenance maintenance) {
        if (maintenance.getDateDebut() == null
                || (maintenance.getDateFin() != null && maintenance.getDateFin().isBefore(maintenance.getDateDebut()))) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
    }

    private Maintenance toEntity(MaintenanceDTO dto) {
        Vehicule vehicule = vehiculeRepository.findById(dto.getIdVehicule())
                .orElseThrow(() -> new ResourceNotFoundException("Véhicule", dto.getIdVehicule()));

        Maintenance maintenance = new Maintenance();
        maintenance.setDateDebut(dto.getDateDebut());
        maintenance.setDateFin(dto.getDateFin());
        maintenance.setDescription(dto.getDescription());
        maintenance.setVehicule(vehicule);
        return maintenance;
    }
}
