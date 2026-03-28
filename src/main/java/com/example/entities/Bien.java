package com.example.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "biens")
public class Bien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String reference;

    @Column(nullable = false)
    private String ville;

    @Column(nullable = false)
    private String type; // Appartement, Maison, Local commercial, etc.

    @Column(nullable = false)
    private Double loyerMensuel;

    @Column(nullable = false)
    private boolean disponible;

    @OneToMany(mappedBy = "bien", cascade = CascadeType.ALL)
    private List<Bail> baux;

    public Bien() {}

    public Bien(String reference, String ville, String type, Double loyerMensuel, boolean disponible) {
        this.reference = reference;
        this.ville = ville;
        this.type = type;
        this.loyerMensuel = loyerMensuel;
        this.disponible = disponible;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Double getLoyerMensuel() { return loyerMensuel; }
    public void setLoyerMensuel(Double loyerMensuel) { this.loyerMensuel = loyerMensuel; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public List<Bail> getBaux() { return baux; }
    public void setBaux(List<Bail> baux) { this.baux = baux; }
}