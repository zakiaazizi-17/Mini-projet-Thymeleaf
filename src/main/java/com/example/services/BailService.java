package com.example.services;

import com.example.entities.Bail;
import com.example.entities.Bien;
import com.example.repositories.BailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
public class BailService {

    @Autowired
    private BailRepository bailRepository;

    @Autowired
    private BienService bienService;

    public List<Bail> getAll() {
        return bailRepository.findAll();
    }

    public Bail getById(Long id) {
        return bailRepository.findById(id).orElse(null);
    }

    @Transactional
    public Bail save(Bail bail) {
        // Si le bail est actif, marquer le bien comme non disponible
        if ("Actif".equals(bail.getStatut())) {
            Bien bien = bail.getBien();
            bien.setDisponible(false);
            bienService.save(bien);
        }
        return bailRepository.save(bail);
    }

    @Transactional
    public void delete(Long id) {
        Bail bail = getById(id);
        if (bail != null && "Actif".equals(bail.getStatut())) {
            // Si le bail actif est supprimé, remettre le bien disponible
            Bien bien = bail.getBien();
            bien.setDisponible(true);
            bienService.save(bien);
        }
        bailRepository.deleteById(id);
    }

    public List<Bail> filtrer(String statut, LocalDate debut, LocalDate fin) {
        if (statut != null && !statut.isEmpty()) {
            return bailRepository.findByStatut(statut);
        }
        if (debut != null && fin != null) {
            return bailRepository.findByDateDebutBetween(debut, fin);
        }
        return bailRepository.findAll();
    }

    public List<Bail> getBailsActifs() {
        return bailRepository.findByStatut("Actif");
    }

    public double getTauxOccupation() {
        List<Bien> allBiens = bienService.getAll();
        long biensLoues = allBiens.stream().filter(b -> !b.isDisponible()).count();
        return allBiens.isEmpty() ? 0 : (biensLoues * 100.0 / allBiens.size());
    }

    public double getLoyersPerçusParTrimestre(int annee, int trimestre) {
        LocalDate debutTrimestre;
        LocalDate finTrimestre;

        switch (trimestre) {
            case 1:
                debutTrimestre = LocalDate.of(annee, 1, 1);
                finTrimestre = LocalDate.of(annee, 3, 31);
                break;
            case 2:
                debutTrimestre = LocalDate.of(annee, 4, 1);
                finTrimestre = LocalDate.of(annee, 6, 30);
                break;
            case 3:
                debutTrimestre = LocalDate.of(annee, 7, 1);
                finTrimestre = LocalDate.of(annee, 9, 30);
                break;
            case 4:
                debutTrimestre = LocalDate.of(annee, 10, 1);
                finTrimestre = LocalDate.of(annee, 12, 31);
                break;
            default:
                return 0;
        }

        List<Bail> bailsActifs = bailRepository.findActiveBailsAtDate(debutTrimestre);
        double totalLoyers = 0;

        for (Bail bail : bailsActifs) {
            if (bail.getDateDebut().isBefore(finTrimestre) &&
                    (bail.getDateFin() == null || bail.getDateFin().isAfter(debutTrimestre))) {
                totalLoyers += bail.getBien().getLoyerMensuel() * 3;
            }
        }

        return totalLoyers;
    }
}