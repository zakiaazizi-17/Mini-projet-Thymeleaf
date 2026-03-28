package com.example.services;

import com.example.entities.Locataire;
import com.example.repositories.LocataireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LocataireService {

    @Autowired
    private LocataireRepository locataireRepository;

    public List<Locataire> getAll() {
        return locataireRepository.findAll();
    }

    public Locataire getById(Long id) {
        return locataireRepository.findById(id).orElse(null);
    }

    public Locataire save(Locataire locataire) {
        return locataireRepository.save(locataire);
    }

    public void delete(Long id) {
        locataireRepository.deleteById(id);
    }

    public Locataire findByCin(String cin) {
        return locataireRepository.findByCin(cin).orElse(null);
    }
}