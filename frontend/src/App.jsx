import React, { useState } from 'react';
import ChoixFilm from './components/ChoixFilm.jsx';
import GrilleSalle from './components/GrilleSalle.jsx';
import Historique from './components/Historique.jsx';

export default function App() {
  const [onglet, setOnglet] = useState('reservation');
  const [seanceId, setSeanceId] = useState(null);
  const [rafraichirCle, setRafraichirCle] = useState(0);

  return (
    <div className="conteneur">
      <h1>🎬 Système de Réservation de Cinéma</h1>

      <div className="onglets">
        <button
          className={`onglet ${onglet === 'reservation' ? 'actif' : ''}`}
          onClick={() => { setOnglet('reservation'); setSeanceId(null); }}
        >
          Réservation
        </button>
        <button
          className={`onglet ${onglet === 'historique' ? 'actif' : ''}`}
          onClick={() => setOnglet('historique')}
        >
          Historique
        </button>
      </div>

      {onglet === 'reservation' && !seanceId && (
        <ChoixFilm onSeanceChoisie={setSeanceId} />
      )}

      {onglet === 'reservation' && seanceId && (
        <GrilleSalle
          seanceId={seanceId}
          onRetour={() => setSeanceId(null)}
          onReservationFaite={() => setRafraichirCle(k => k + 1)}
        />
      )}

      {onglet === 'historique' && (
        <Historique rafraichirCle={rafraichirCle} />
      )}
    </div>
  );
}
