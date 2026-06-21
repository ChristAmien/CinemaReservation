package com.cinema.model;

public class Seance {

    private final long id;
    private final Film film;
    private final String heure;
    private final int nbLignes;
    private final int nbColonnes;
    private final Siege[][] grille;

    public Seance(long id, Film film, String heure, int nbLignes, int nbColonnes) {
        this.id = id;
        this.film = film;
        this.heure = heure;
        this.nbLignes = nbLignes;
        this.nbColonnes = nbColonnes;
        this.grille = new Siege[nbLignes][nbColonnes];
        for (int i = 0; i < nbLignes; i++) {
            for (int j = 0; j < nbColonnes; j++) {
                grille[i][j] = new Siege(i, j);
            }
        }
    }

    public long getId() { return id; }
    public Film getFilm() { return film; }
    public String getHeure() { return heure; }
    public int getNbLignes() { return nbLignes; }
    public int getNbColonnes() { return nbColonnes; }
    public Siege getSiege(int ligne, int colonne) { return grille[ligne][colonne]; }
    public Siege[][] getGrille() { return grille; }
}
