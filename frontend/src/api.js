const BASE_URL = 'https://cinemareservation.onrender.com';

async function traiterReponse(res) {
  if (!res.ok) {
    let message = 'Erreur serveur';
    try {
      const data = await res.json();
      message = data.erreur || message;
    } catch (_) {}
    throw new Error(message);
  }
  return res.json();
}

export async function getFilms() {
  const res = await fetch(`${BASE_URL}/films`);
  return traiterReponse(res);
}

export async function getSeances(filmId) {
  const res = await fetch(`${BASE_URL}/films/${filmId}/seances`);
  return traiterReponse(res);
}

export async function getSeanceDetail(seanceId) {
  const res = await fetch(`${BASE_URL}/seances/${seanceId}`);
  return traiterReponse(res);
}

export async function reserver(seanceId, payload) {
  const res = await fetch(`${BASE_URL}/seances/${seanceId}/reserver`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(payload)
  });
  return traiterReponse(res);
}

export async function getReservations() {
  const res = await fetch(`${BASE_URL}/reservations`);
  return traiterReponse(res);
}

export async function annulerReservation(id) {
  const res = await fetch(`${BASE_URL}/reservations/${id}/annuler`, { method: 'POST' });
  return traiterReponse(res);
}
