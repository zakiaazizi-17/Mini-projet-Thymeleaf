package com.example.services;

import com.example.entities.Bien;
import com.example.repositories.BienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BienService {

    @Autowired
    private BienRepository bienRepository;

    public List<Bien> getAll() {
        return bienRepository.findAll();
    }

    public Bien getById(Long id) {
        return bienRepository.findById(id).orElse(null);
    }

    public Bien save(Bien bien) {
        return bienRepository.save(bien);
    }

    public void delete(Long id) {
        bienRepository.deleteById(id);
    }

    public List<Bien> filtrer(String ville, String type, Boolean disponible) {
        if (ville != null && !ville.isEmpty() && type != null && !type.isEmpty() && disponible != null) {
            return bienRepository.findByVilleAndTypeAndDisponible(ville, type, disponible);
        }
        if (ville != null && !ville.isEmpty() && disponible != null) {
            return bienRepository.findByVilleAndDisponible(ville, disponible);
        }
        if (type != null && !type.isEmpty() && disponible != null) {
            return bienRepository.findByTypeAndDisponible(type, disponible);
        }
        if (ville != null && !ville.isEmpty()) {
            return bienRepository.findByVille(ville);
        }
        if (type != null && !type.isEmpty()) {
            return bienRepository.findByType(type);
        }
        if (disponible != null) {
            return bienRepository.findByDisponible(disponible);
        }
        return bienRepository.findAll();
    }

    public long countBiensDisponibles() {
        return bienRepository.findByDisponible(true).size();
    }

    public long countBiensLoues() {
        return bienRepository.findByDisponible(false).size();
    }
}