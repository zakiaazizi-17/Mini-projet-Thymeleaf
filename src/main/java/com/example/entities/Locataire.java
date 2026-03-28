package com.example.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "locataires")
public class Locataire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false, unique = true)
    private String cin;

    @Column(nullable = false)
    private Double revenu;

    @OneToMany(mappedBy = "locataire", cascade = CascadeType.ALL)
    private List<Bail> baux;

    public Locataire() {}

    public Locataire(String nom, String cin, Double revenu) {
        this.nom = nom;
        this.cin = cin;
        this.revenu = revenu;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }

    public Double getRevenu() { return revenu; }
    public void setRevenu(Double revenu) { this.revenu = revenu; }

    public List<Bail> getBaux() { return baux; }
    public void setBaux(List<Bail> baux) { this.baux = baux; }
}