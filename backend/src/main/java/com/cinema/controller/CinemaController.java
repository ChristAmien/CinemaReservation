package com.cinema.controller;

import com.cinema.model.*;
import com.cinema.model.dto.Dto;
import com.cinema.service.CinemaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class CinemaController {

    private final CinemaService service;

    public CinemaController(CinemaService service) {
        this.service = service;
    }

    @GetMapping("/films")
    public List<Dto.FilmDto> getFilms() {
        return service.getFilms().stream().map(Dto.FilmDto::new).collect(Collectors.toList());
    }

    @GetMapping("/films/{filmId}/seances")
    public List<Dto.SeanceResumeDto> getSeances(@PathVariable long filmId) {
        return service.getSeancesPourFilm(filmId).stream()
                .map(Dto.SeanceResumeDto::new)
                .collect(Collectors.toList());
    }

    @GetMapping("/seances/{id}")
    public ResponseEntity<Dto.SeanceDetailDto> getSeance(@PathVariable long id) {
        return service.getSeance(id)
                .map(s -> ResponseEntity.ok(new Dto.SeanceDetailDto(s)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/seances/{id}/reserver")
    public ResponseEntity<?> reserver(@PathVariable long id, @RequestBody Dto.ReservationRequest req) {
        var seanceOpt = service.getSeance(id);
        if (seanceOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Seance seance = seanceOpt.get();

        if (req.client == null || req.client.isBlank()) {
            return ResponseEntity.badRequest().body(erreur("Le nom du client est requis."));
        }
        if (req.sieges == null || req.sieges.isEmpty()) {
            return ResponseEntity.badRequest().body(erreur("Veuillez sélectionner au moins un siège."));
        }

        Categorie categorie;
        try {
            categorie = Categorie.valueOf(req.categorie);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(erreur("Catégorie invalide."));
        }

        List<Siege> sieges = req.sieges.stream()
                .map(p -> seance.getSiege(p.ligne, p.colonne))
                .collect(Collectors.toList());

        try {
            Reservation r = service.reserver(seance, req.client, categorie, sieges);
            return ResponseEntity.ok(new Dto.ReservationDto(r));
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(erreur(e.getMessage()));
        }
    }

    @GetMapping("/reservations")
    public List<Dto.ReservationDto> getReservations() {
        return service.getReservations().stream().map(Dto.ReservationDto::new).collect(Collectors.toList());
    }

    @PostMapping("/reservations/{id}/annuler")
    public ResponseEntity<?> annuler(@PathVariable long id) {
        return service.annulerReservation(id)
                .map(r -> ResponseEntity.ok(new Dto.ReservationDto(r)))
                .orElse(ResponseEntity.notFound().build());
    }

    private static java.util.Map<String, String> erreur(String message) {
        return java.util.Map.of("erreur", message);
    }
}
