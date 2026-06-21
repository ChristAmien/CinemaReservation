package com.cinema.model;

public class Siege {

    public enum Statut { LIBRE, RESERVE }

    private final int ligne;
    private final int colonne;
    private Statut statut = Statut.LIBRE;
    private Categorie categorieReservation;
    private String clientReservation;

    public Siege(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
    }

    public int getLigne() { return ligne; }
    public int getColonne() { return colonne; }
    public Statut getStatut() { return statut; }
    public void setStatut(Statut statut) { this.statut = statut; }
    public Categorie getCategorieReservation() { return categorieReservation; }
    public void setCategorieReservation(Categorie c) { this.categorieReservation = c; }
    public String getClientReservation() { return clientReservation; }
    public void setClientReservation(String c) { this.clientReservation = c; }

    public void liberer() {
        this.statut = Statut.LIBRE;
        this.categorieReservation = null;
        this.clientReservation = null;
    }

    public String getLabel() {
        char lettre = (char) ('A' + ligne);
        return lettre + String.valueOf(colonne + 1);
    }
}
