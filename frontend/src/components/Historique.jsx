import React, { useEffect, useState } from 'react';
import { getReservations, annulerReservation } from '../api.js';

export default function Historique({ rafraichirCle }) {
  const [reservations, setReservations] = useState([]);

  useEffect(() => {
    charger();
  }, [rafraichirCle]);

  function charger() {
    getReservations().then(setReservations);
  }

  async function annuler(id) {
    if (!window.confirm(`Annuler la réservation #${id} ?`)) return;
    await annulerReservation(id);
    charger();
  }

  return (
    <div className="carte">
      <h2>Historique des réservations</h2>
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Client</th>
            <th>Film</th>
            <th>Séance</th>
            <th>Places</th>
            <th>Catégorie</th>
            <th>Total</th>
            <th>Date</th>
            <th>Statut</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {reservations.map(r => (
            <tr key={r.id}>
              <td>{r.id}</td>
              <td>{r.client}</td>
              <td>{r.filmTitre}</td>
              <td>{r.heureSeance}</td>
              <td>{r.places}</td>
              <td>{r.categorie}</td>
              <td>{r.prixTotal} FCFA</td>
              <td>{r.date}</td>
              <td className={r.annulee ? 'statut-annulee' : 'statut-active'}>
                {r.annulee ? 'Annulée' : 'Active'}
              </td>
              <td>
                {!r.annulee && (
                  <button className="secondaire" onClick={() => annuler(r.id)}>
                    Annuler
                  </button>
                )}
              </td>
            </tr>
          ))}
          {reservations.length === 0 && (
            <tr><td colSpan="10">Aucune réservation pour le moment.</td></tr>
          )}
        </tbody>
      </table>
    </div>
  );
}
