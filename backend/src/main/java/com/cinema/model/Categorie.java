package com.cinema.model;

public enum Categorie {
    NORMAL("Normal", 3000),
    ETUDIANT("Étudiant", 2000);

    private final String libelle;
    private final double prix;

    Categorie(String libelle, double prix) {
        this.libelle = libelle;
        this.prix = prix;
    }

    public String getLibelle() {
        return libelle;
    }

    public double getPrix() {
        return prix;
    }
}
