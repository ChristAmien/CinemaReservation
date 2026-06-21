package com.cinema.model;

public class Film {

    private final long id;
    private final String titre;
    private final String genre;
    private final int dureeMinutes;

    public Film(long id, String titre, String genre, int dureeMinutes) {
        this.id = id;
        this.titre = titre;
        this.genre = genre;
        this.dureeMinutes = dureeMinutes;
    }

    public long getId() { return id; }
    public String getTitre() { return titre; }
    public String getGenre() { return genre; }
    public int getDureeMinutes() { return dureeMinutes; }
}
