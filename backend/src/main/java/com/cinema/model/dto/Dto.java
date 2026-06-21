package com.cinema.model.dto;

import com.cinema.model.*;

import java.util.ArrayList;
import java.util.List;

public class Dto {

    public static class FilmDto {
        public long id;
        public String titre;
        public String genre;
        public int dureeMinutes;

        public FilmDto(Film f) {
            this.id = f.getId();
            this.titre = f.getTitre();
            this.genre = f.getGenre();
            this.dureeMinutes = f.getDureeMinutes();
        }
    }

    public static class SeanceResumeDto {
        public long id;
        public String heure;
        public long filmId;

        public SeanceResumeDto(Seance s) {
            this.id = s.getId();
            this.heure = s.getHeure();
            this.filmId = s.getFilm().getId();
        }
    }

    public static class SiegeDto {
        public int ligne;
        public int colonne;
        public String label;
        public String statut;

        public SiegeDto(Siege s) {
            this.ligne = s.getLigne();
            this.colonne = s.getColonne();
            this.label = s.getLabel();
            this.statut = s.getStatut().name();
        }
    }

    public static class SeanceDetailDto {
        public long id;
        public String heure;
        public FilmDto film;
        public int nbLignes;
        public int nbColonnes;
        public List<SiegeDto> sieges = new ArrayList<>();

        public SeanceDetailDto(Seance s) {
            this.id = s.getId();
            this.heure = s.getHeure();
            this.film = new FilmDto(s.getFilm());
            this.nbLignes = s.getNbLignes();
            this.nbColonnes = s.getNbColonnes();
            for (int i = 0; i < s.getNbLignes(); i++) {
                for (int j = 0; j < s.getNbColonnes(); j++) {
                    sieges.add(new SiegeDto(s.getSiege(i, j)));
                }
            }
        }
    }

    public static class ReservationDto {
        public long id;
        public String client;
        public String filmTitre;
        public String heureSeance;
        public String places;
        public String categorie;
        public double prixTotal;
        public String date;
        public boolean annulee;

        public ReservationDto(Reservation r) {
            this.id = r.getId();
            this.client = r.getClient();
            this.filmTitre = r.getSeance().getFilm().getTitre();
            this.heureSeance = r.getSeance().getHeure();
            this.places = r.getSiegesLabels();
            this.categorie = r.getCategorie().getLibelle();
            this.prixTotal = r.getPrixTotal();
            this.date = r.getDateFormatee();
            this.annulee = r.isAnnulee();
        }
    }

    /** Corps de requête pour créer une réservation. */
    public static class ReservationRequest {
        public String client;
        public String categorie; // "NORMAL" ou "ETUDIANT"
        public List<PositionSiege> sieges;
    }

    public static class PositionSiege {
        public int ligne;
        public int colonne;
    }
}
