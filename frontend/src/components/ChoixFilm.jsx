import React, { useEffect, useState } from 'react';
import { getFilms, getSeances } from '../api.js';

export default function ChoixFilm({ onSeanceChoisie }) {
  const [films, setFilms] = useState([]);
  const [seances, setSeances] = useState([]);
  const [filmId, setFilmId] = useState('');
  const [seanceId, setSeanceId] = useState('');

  useEffect(() => {
    getFilms().then(data => {
      setFilms(data);
      if (data.length > 0) setFilmId(String(data[0].id));
    });
  }, []);

  useEffect(() => {
    if (!filmId) return;
    getSeances(filmId).then(data => {
      setSeances(data);
      setSeanceId(data.length > 0 ? String(data[0].id) : '');
    });
  }, [filmId]);

  return (
    <div className="carte">
      <h2>Réservation de places de cinéma</h2>

      <label>Choisir un film</label>
      <select value={filmId} onChange={e => setFilmId(e.target.value)}>
        {films.map(f => (
          <option key={f.id} value={f.id}>
            {f.titre} ({f.genre}, {f.dureeMinutes} min)
          </option>
        ))}
      </select>

      <label>Choisir une séance</label>
      <select value={seanceId} onChange={e => setSeanceId(e.target.value)}>
        {seances.map(s => (
          <option key={s.id} value={s.id}>{s.heure}</option>
        ))}
        {seances.length === 0 && <option>Aucune séance disponible</option>}
      </select>

      <button
        className="principal"
        disabled={!seanceId}
        onClick={() => onSeanceChoisie(seanceId)}
      >
        Afficher la salle →
      </button>
    </div>
  );
}
