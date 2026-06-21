package com.cinema.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Reservation {

    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final long id;
    private final String client;
    private final Seance seance;
    private final List<Siege> sieges;
    private final Categorie categorie;
    private final double prixTotal;
    private final LocalDateTime dateReservation;
    private boolean annulee = false;

    public Reservation(long id, String client, Seance seance, List<Siege> sieges, Categorie categorie) {
        this.id = id;
        this.client = client;
        this.seance = seance;
        this.sieges = sieges;
        this.categorie = categorie;
        this.prixTotal = sieges.size() * categorie.getPrix();
        this.dateReservation = LocalDateTime.now();
    }

    public long getId() { return id; }
    public String getClient() { return client; }
    public Seance getSeance() { return seance; }
    public List<Siege> getSieges() { return sieges; }
    public Categorie getCategorie() { return categorie; }
    public double getPrixTotal() { return prixTotal; }
    public boolean isAnnulee() { return annulee; }

    public void annuler() {
        this.annulee = true;
        for (Siege s : sieges) s.liberer();
    }

    public String getDateFormatee() { return dateReservation.format(FORMAT); }

    public String getSiegesLabels() {
        StringBuilder sb = new StringBuilder();
        for (Siege s : sieges) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(s.getLabel());
        }
        return sb.toString();
    }
}
