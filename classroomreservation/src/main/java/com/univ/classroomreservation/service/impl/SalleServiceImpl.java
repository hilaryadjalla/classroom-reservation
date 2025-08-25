package com.univ.classroomreservation.service.impl;

import com.univ.classroomreservation.dao.SalleRepository;
import com.univ.classroomreservation.model.Salle;
import com.univ.classroomreservation.service.SalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SalleServiceImpl implements SalleService {

    private final SalleRepository repo;

    public SalleServiceImpl(SalleRepository repo) {
        this.repo = repo;
    }

    @Override
    public Salle creer(Salle s) {
        return repo.save(s);
    }

    @Override
    public List<Salle> lister() {
        return repo.findAll();
    }

    @Override
    public Optional<Salle> chercherParId(Long id) {
        return repo.findById(id);
    }

    @Override
    public Optional<Salle> chercherParCode(String code) {
        return repo.findByCode(code);
    }

    @Override
    public void supprimer(Long id) {
        repo.deleteById(id);
    }

    @Override
    public Salle trouverParId(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Salle non trouvée"));
    }
}
