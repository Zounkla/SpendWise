# SpendWise — Roadmap

> Suivi des sprints. Alimenté au fur et à mesure (voir `CLAUDE.md`).
> Source : `SPECIFICATIONS.md` §14. Version : 0.1 — Sprint 0.

Légende : ⬜ à faire · 🟨 en cours · ✅ terminé

## Sprint 0 — Initialisation ✅

Objectifs :
- ✅ Créer le dépôt Git.
- ✅ Initialiser le projet Android.
- ✅ Initialiser le backend FastAPI.
- ✅ Configurer les environnements.
- ✅ Définir les conventions de développement (`CLAUDE.md`).
- ✅ Préparer la documentation (`SPECIFICATIONS.md`, `ARCHITECTURE.md`, `ROADMAP.md`).

Livrable : structure technique fonctionnelle.

### Tests Sprint 0
- Backend : `cd backend && python3 -m venv .venv && source .venv/bin/activate && pip install -r requirements.txt && pytest` → 1 test OK (`/health`).
- Backend (manuel) : `uvicorn app.main:app --reload` puis GET http://127.0.0.1:8000/health → `{"status":"ok",...}`.
- Android : ouvrir le projet dans Android Studio (Gradle JDK = 17), laisser Gradle sync, puis Run `app` → écran "SpendWise — Sprint 0".

## Sprint 1 — Fondations Android ✅

Objectifs :
- ✅ Configurer Jetpack Compose.
- ✅ Configurer Navigation Compose.
- ✅ Créer le thème graphique.
- ✅ Créer la navigation principale.
- ✅ Créer les écrans vides.

Livrable : application navigable.

### Tests Sprint 1
- Ouvrir le projet dans Android Studio, laisser Gradle sync, puis Run `app`.
- Vérifier la barre de navigation en bas avec 4 onglets : Tableau de bord, Dépenses, Budgets, Paramètres.
- Chaque onglet affiche « … — écran à implémenter ».

## Sprint 2 — Gestion des dépenses ✅

Objectifs :
- ✅ Définir les modèles (`Expense`, `Category`, `ExpenseOrigin`, `PaymentMethod`).
- ✅ Configurer Room (entities, DAO, database + catégories par défaut).
- ✅ Développer les formulaires (`AddExpenseScreen`).
- ✅ Développer les opérations CRUD (`ExpenseRepository`, `ExpensesViewModel`, `AddExpenseViewModel`).
- ✅ Afficher l'historique (`ExpensesScreen` + total).

Livrable : application de suivi des dépenses locale.

### Tests Sprint 2
- Ouvrir le projet dans Android Studio, laisser Gradle sync, puis Run `app`.
- Aller dans l'onglet « Dépenses » → écran d'historique vide avec total à 0,00 €.
- Appuyer sur « Ajouter » → formulaire : saisir montant (ex. 12.50), description, choisir catégorie + moyen de paiement, « Enregistrer ».
- Retour à la liste : la dépense apparaît avec le bon montant, la bonne catégorie et le total mis à jour.
- Supprimer la dépense (icône corbeille) → elle disparaît et le total se recalcule.
- Fermer/rouvrir l'app → les dépenses persistent (Room).

## Sprint 3 — Dashboard et budgets ⬜

Objectifs :
- ⬜ Calculer les totaux.
- ⬜ Ajouter les graphiques.
- ⬜ Ajouter les catégories.
- ⬜ Développer les budgets.
- ⬜ Afficher les indicateurs.

Livrable : application de suivi des dépenses complète sans IA.

## Sprint 4 — Backend et synchronisation ⬜

Objectifs :
- ⬜ Développer les endpoints.
- ⬜ Configurer PostgreSQL.
- ⬜ Développer les services métier.
- ⬜ Connecter Android au backend.
- ⬜ Gérer les erreurs réseau.

Livrable : application connectée à son backend.

## Sprints suivants ⬜

À définir (assistant IA, tool calling, validation des actions, analyses, notifications) — cf. `SPECIFICATIONS.md` §14 pour la suite.