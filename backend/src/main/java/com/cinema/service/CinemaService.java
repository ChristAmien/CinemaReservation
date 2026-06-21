package com.cinema.service;

import com.cinema.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CinemaService {

    private final List<Film> films = new ArrayList<>();
    private final List<Seance> seances = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    private final AtomicLong reservationIdGen = new AtomicLong(1);

    public CinemaService() {
        Film f1 = new Film(1, "Avengers: Nouvelle Ère", "Action", 140);
        Film f2 = new Film(2, "Le Roi Lion 2", "Animation", 105);
        Film f3 = new Film(3, "Amour à Abidjan", "Comédie", 95);
        Film f4 = new Film(4, "Spider-Man: Retour à New York", "Action", 130);
        Film f5 = new Film(5, "Michael Jackson: Légende", "Biopic", 120);

        films.add(f1);
        films.add(f2);
        films.add(f3);
        films.add(f4);
        films.add(f5);
        
        seances.add(new Seance(5, f4, "15:30", 5, 8));
        seances.add(new Seance(6, f5, "19:00", 5, 8));
        seances.add(new Seance(1, f1, "14:00", 5, 8));
        seances.add(new Seance(2, f1, "20:30", 5, 8));
        seances.add(new Seance(3, f2, "16:00", 4, 6));
        seances.add(new Seance(4, f3, "18:15", 5, 8));
    }

    public List<Film> getFilms() {
        return films;
    }

    public List<Seance> getSeancesPourFilm(long filmId) {
        List<Seance> result = new ArrayList<>();
        for (Seance s : seances) {
            if (s.getFilm().getId() == filmId)
                result.add(s);
        }
        return result;
    }

    public Optional<Seance> getSeance(long id) {
        return seances.stream().filter(s -> s.getId() == id).findFirst();
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public synchronized Reservation reserver(Seance seance, String client, Categorie categorie,
            List<Siege> siegesChoisis) {
        for (Siege s : siegesChoisis) {
            if (s.getStatut() == Siege.Statut.RESERVE) {
                throw new IllegalStateException("Le siège " + s.getLabel() + " est déjà réservé.");
            }
        }
        for (Siege s : siegesChoisis) {
            s.setStatut(Siege.Statut.RESERVE);
            s.setCategorieReservation(categorie);
            s.setClientReservation(client);
        }
        Reservation r = new Reservation(reservationIdGen.getAndIncrement(), client, seance, siegesChoisis, categorie);
        reservations.add(r);
        return r;
    }

    public synchronized Optional<Reservation> annulerReservation(long id) {
        Optional<Reservation> opt = reservations.stream().filter(r -> r.getId() == id).findFirst();
        opt.ifPresent(Reservation::annuler);
        return opt;
    }
}
