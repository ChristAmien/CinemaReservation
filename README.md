# Système de Réservation de Cinéma — React + Java (Spring Boot)

## Architecture
- `backend/` : API REST en Java (Spring Boot, Maven)
- `frontend/` : Interface graphique en React (Vite)

## Bibliothèques nécessaires

### Backend (Java)
- **JDK 17 ou plus** (vérifier avec `java -version`)
- **Maven** (vérifier avec `mvn -version`)
  - Si tu utilises Eclipse : installe le plugin **m2e** (souvent déjà inclus dans "Eclipse IDE for Java EE/Enterprise Developers" ou via Help > Eclipse Marketplace > "Maven Integration for Eclipse")
  - Maven téléchargera automatiquement Spring Boot (`spring-boot-starter-web`) au premier lancement — il faut une connexion internet la première fois.

### Frontend (React)
- **Node.js** (version 18+) et npm — télécharger sur https://nodejs.org/
- Les bibliothèques React/Vite sont listées dans `frontend/package.json` et s'installent avec `npm install`.

## Lancer le backend (port 8080)

### En ligne de commande
```bash
cd backend
mvn spring-boot:run
```

### Dans Eclipse
1. File → Import → Maven → Existing Maven Projects → sélectionner le dossier `backend`
2. Clic droit sur le projet → Run As → Maven build... → Goals: `spring-boot:run`
3. Ou clic droit sur `CinemaApplication.java` → Run As → Java Application

Le serveur démarre sur `http://localhost:8080`.

## Lancer le frontend (port 5173)
```bash
cd frontend
npm install
npm run dev
```

Ouvre ensuite `http://localhost:5173` dans ton navigateur.

**Important** : le backend doit être démarré avant ou en même temps que le frontend, sinon les appels API échoueront.

## Fonctionnalités
- Choix du film et de la séance
- Grille de salle interactive (cliquer pour sélectionner des sièges)
- Réservation avec nom du client et catégorie (Normal / Étudiant)
- Calcul automatique du prix total
- Historique des réservations avec annulation (libère les sièges)

## Endpoints API (backend)
- `GET /api/films`
- `GET /api/films/{filmId}/seances`
- `GET /api/seances/{id}`
- `POST /api/seances/{id}/reserver`
- `GET /api/reservations`
- `POST /api/reservations/{id}/annuler`
