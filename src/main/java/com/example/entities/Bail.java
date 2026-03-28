package com.example.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "baux")
public class Bail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate dateDebut;

    private LocalDate dateFin;

    @Column(nullable = false)
    private String statut; // Actif, Résilié, Terminé

    @Column(nullable = false)
    private Double depotGarantie;

    @ManyToOne
    @JoinColumn(name = "bien_id", nullable = false)
    private Bien bien;

    @ManyToOne
    @JoinColumn(name = "locataire_id", nullable = false)
    private Locataire locataire;

    public Bail() {}

    public Bail(LocalDate dateDebut, LocalDate dateFin, String statut, Double depotGarantie, Bien bien, Locataire locataire) {
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.statut = statut;
        this.depotGarantie = depotGarantie;
        this.bien = bien;
        this.locataire = locataire;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }

    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Double getDepotGarantie() { return depotGarantie; }
    public void setDepotGarantie(Double depotGarantie) { this.depotGarantie = depotGarantie; }

    public Bien getBien() { return bien; }
    public void setBien(Bien bien) { this.bien = bien; }

    public Locataire getLocataire() { return locataire; }
    public void setLocataire(Locataire locataire) { this.locataire = locataire; }
}