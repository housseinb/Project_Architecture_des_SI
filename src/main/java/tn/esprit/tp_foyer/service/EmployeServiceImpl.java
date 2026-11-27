package tn.esprit.tp_foyer.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tp_foyer.domain.Employe;
import tn.esprit.tp_foyer.domain.Agence;
import tn.esprit.tp_foyer.exception.ResourceNotFoundException;
import tn.esprit.tp_foyer.repository.IAgenceRepository;
import tn.esprit.tp_foyer.repository.IEmployeRepository;
import tn.esprit.tp_foyer.web.dto.EmployeRequestDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;

    @Override
    public Employe create(Employe employe) {
        if (employe.getIdEmploye() != null) {
            throw new IllegalArgumentException("Un nouvel employé ne doit pas avoir d'identifiant");
        }
        validate(employe);
        return employeRepository.save(employe);
    }

    @Override
    public Employe create(EmployeRequestDTO dto) {
        return create(toEntity(dto));
    }

    @Override
    public Employe findById(Long id) {
        return employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employé", id));
    }

    @Override
    public List<Employe> findAll() {
        return employeRepository.findAll();
    }

    @Override
    public Employe update(Long id, Employe employe) {
        validate(employe);
        Employe existing = findById(id);
        existing.setNom(employe.getNom());
        existing.setPrenom(employe.getPrenom());
        existing.setRole(employe.getRole());
        existing.setAgence(employe.getAgence());
        return employeRepository.save(existing);
    }

    @Override
    public Employe update(Long id, EmployeRequestDTO dto) {
        return update(id, toEntity(dto));
    }

    @Override
    public void deleteById(Long id) {
        if (!employeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employé", id);
        }
        employeRepository.deleteById(id);
    }

    private void validate(Employe employe) {
        if (employe.getNom() == null || employe.getNom().isBlank()
                || employe.getPrenom() == null || employe.getPrenom().isBlank()) {
            throw new IllegalArgumentException("Le nom et le prénom de l'employé sont obligatoires");
        }
    }

    private Employe toEntity(EmployeRequestDTO dto) {
        Agence agence = agenceRepository.findById(dto.getIdAgence())
                .orElseThrow(() -> new ResourceNotFoundException("Agence", dto.getIdAgence()));

        Employe employe = new Employe();
        employe.setNom(dto.getNom());
        employe.setPrenom(dto.getPrenom());
        employe.setRole(dto.getRole());
        employe.setAgence(agence);
        return employe;
    }
}
