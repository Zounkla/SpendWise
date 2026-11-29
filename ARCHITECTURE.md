# SpendWise — Architecture

> Document d'architecture technique. Alimenté au fur et à mesure des choix d'implémentation (voir `CLAUDE.md`).
> Version : 0.1 — Sprint 0 (Initialisation)

## 1. Vue d'ensemble

SpendWise est une application Android de suivi des dépenses personnelles avec assistant IA agentique.
L'architecture cible est **client/serveur** :

- **Client Android** (Kotlin, Jetpack Compose, MVVM) — interface graphique + assistant conversationnel.
- **Backend** (Python, FastAPI, SQLAlchemy, PostgreSQL) — logique métier déterministe, persistance, orchestration de l'agent IA.
- **Fournisseur IA** (API OpenAI, Tool Calling) — raisonnement de l'agent ; les calculs financiers restent côté backend.

Principe directeur (cf. SPECIFICATIONS §1.4) : **les calculs ne sont jamais approximés par le LLM**. L'agent appelle des outils métier ; le backend exécute et renvoie des résultats déterministes.

## 2. Composants

### 2.1 Client Android

| Couche | Responsabilité | Stack |
|---|---|---|
| Présentation | Écrans Compose, navigation | Jetpack Compose, Material 3, Navigation Compose |
| ViewModel | État UI, exposition des flux | MVVM, Coroutines, Flow |
| Domaine | Modèles, cas d'usage | Kotlin |
| Données | Cache local, appels réseau | Room (local), Retrofit (remote) |
| DI | Injection de dépendances | Hilt |

### 2.2 Backend

| Couche | Responsabilité | Stack |
|---|---|---|
| API | Endpoints REST, validation | FastAPI, Pydantic |
| Services métier | Calculs, règles, orchestration agent | Python |
| Persistance | Accès données | SQLAlchemy, PostgreSQL |
| Intégration IA | Tool calling, prompts | API OpenAI |

### 2.3 Agent IA

- Tool Calling : l'agent dispose d'outils métier (créer une dépense, interroger statistiques, etc.).
- Toute action modifiant les données passe par une **validation utilisateur** (F09).
- LangGraph : phase ultérieure, non incluse au Sprint 0.

## 3. Flux de données

1. L'utilisateur interagit avec l'UI (manuelle ou conversationnelle).
2. Le ViewModel appelle un cas d'usage.
3. Le cas d'usage accède au cache Room et/ou à l'API backend via Retrofit.
4. Le backend applique les règles métier, persiste dans PostgreSQL, renvoie une réponse déterministe.
5. Pour l'agent : le backend orchestre l'IA (tool calling) ; les actions sensibles repassent par l'UI pour validation.

## 4. Décisions d'implémentation (journal)

> À compléter à chaque sprint. Format : date — décision — justification.

- Sprint 0 — Structure technique initiale : dépôt Git, squelette Android + backend FastAPI, environnements, conventions, documentation (`ARCHITECTURE.md`, `ROADMAP.md`).
- Sprint 1 — Fondations Android : Compose + Navigation Compose, thème Material 3, barre de navigation (4 destinations : Dashboard, Dépenses, Budgets, Paramètres), écrans vides.
- Sprint 2 — Gestion des dépenses : modèles domaine (`Expense`, `Category`, `ExpenseOrigin`, `PaymentMethod`), persistance Room (`ExpenseEntity`, `CategoryEntity`, DAOs, `SpendWiseDatabase` avec catégories par défaut), mappers entity↔domaine, `ExpenseRepository`, ViewModels (`ExpensesViewModel`, `AddExpenseViewModel`), écrans Compose (`ExpensesScreen` historique + total, `AddExpenseScreen` formulaire), navigation Dépenses → Ajouter. Montant stocké en `String` (précision `BigDecimal`), dates en ISO-8601.

## 5. Sécurité

- Clés API jamais exposées côté client (cf. `CLAUDE.md` règle 8).
- Isolation des données par utilisateur.
- Validation des actions côté backend.
- Pas d'authentification forte au MVP (profil local), mais identifiant utilisateur présent pour évoluer vers le multi-utilisateur.

## 6. Références

- `SPECIFICATIONS.md` — spécifications fonctionnelles et techniques.
- `ROADMAP.md` — suivi des sprints.
- `CLAUDE.md` — instructions de développement.