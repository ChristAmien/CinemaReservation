import React, { useEffect, useState } from 'react';
import { getSeanceDetail, reserver } from '../api.js';

const PRIX = { NORMAL: 3000, ETUDIANT: 2000 };

export default function GrilleSalle({ seanceId, onRetour, onReservationFaite }) {
  const [seance, setSeance] = useState(null);
  const [selection, setSelection] = useState(new Set());
  const [client, setClient] = useState('');
  const [categorie, setCategorie] = useState('NORMAL');
  const [erreur, setErreur] = useState('');

  useEffect(() => {
    chargerSeance();
  }, [seanceId]);

  function chargerSeance() {
    setErreur('');
    setSelection(new Set());
    getSeanceDetail(seanceId).then(setSeance).catch(e => setErreur(e.message));
  }

  function basculerSiege(siege) {
    if (siege.statut === 'RESERVE') return;
    const cle = `${siege.ligne}-${siege.colonne}`;
    const copie = new Set(selection);
    if (copie.has(cle)) copie.delete(cle);
    else copie.add(cle);
    setSelection(copie);
  }

  function classeSiege(siege) {
    if (siege.statut === 'RESERVE') return 'siege reserve';
    const cle = `${siege.ligne}-${siege.colonne}`;
    if (selection.has(cle)) return 'siege selectionne';
    return 'siege libre';
  }

  async function confirmerReservation() {
    setErreur('');
    if (selection.size === 0) {
      setErreur('Veuillez sélectionner au moins une place.');
      return;
    }
    if (!client.trim()) {
      setErreur('Veuillez saisir le nom du client.');
      return;
    }
    const sieges = Array.from(selection).map(cle => {
      const [ligne, colonne] = cle.split('-').map(Number);
      return { ligne, colonne };
    });

    try {
      const res = await reserver(seanceId, { client, categorie, sieges });
      alert(`Réservation confirmée !\nClient : ${res.client}\nPlaces : ${res.places}\nTotal : ${res.prixTotal} FCFA`);
      setClient('');
      chargerSeance();
      onReservationFaite();
    } catch (e) {
      setErreur(e.message);
    }
  }

  if (!seance) return <div className="carte">Chargement...</div>;

  const total = selection.size * PRIX[categorie];

  return (
    <div className="carte">
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <h2>{seance.film.titre} — {seance.heure}</h2>
        <button className="secondaire" onClick={onRetour}>← Retour</button>
      </div>

      {erreur && <div className="message-erreur">{erreur}</div>}

      <div className="legende">
        <span><span className="pastille" style={{ background: '#4caf50' }}></span>Libre</span>
        <span><span className="pastille" style={{ background: '#5a5a63' }}></span>Réservé</span>
        <span><span className="pastille" style={{ background: '#ff9800' }}></span>Sélectionné</span>
      </div>

      <div
        className="grille-salle"
        style={{ gridTemplateColumns: `repeat(${seance.nbColonnes}, 1fr)` }}
      >
        {seance.sieges.map(s => (
          <button
            key={`${s.ligne}-${s.colonne}`}
            className={classeSiege(s)}
            onClick={() => basculerSiege(s)}
          >
            {s.label}
          </button>
        ))}
      </div>

      <label>Nom du client</label>
      <input type="text" value={client} onChange={e => setClient(e.target.value)} />

      <label>Catégorie</label>
      <select value={categorie} onChange={e => setCategorie(e.target.value)}>
        <option value="NORMAL">Normal (3000 FCFA)</option>
        <option value="ETUDIANT">Étudiant (2000 FCFA)</option>
      </select>

      <p className="total">Total : {total} FCFA ({selection.size} place{selection.size > 1 ? 's' : ''})</p>

      <button className="principal" onClick={confirmerReservation}>
        Réserver les places sélectionnées
      </button>
    </div>
  );
}
