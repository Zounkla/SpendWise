\# SpendWise - Instructions de développement



\## Présentation



SpendWise est une application Android de suivi

des dépenses personnelles intégrant un agent IA.



\## Documentation obligatoire



Avant toute modification 

\- Lire SPECIFICATIONS.md

\- Consulter ARCHITECTURE.md si disponible et l'alimenter au fur et à mesure pour les choix d'implémentation

\- Consulter ROADMAP.md et l'alimenter au fur et à mesure des sprints pour annoncer ce qui est fait et ce qu'il reste



\## Stack technique



\### Android

\- Kotlin

\- Jetpack Compose

\- Material Design 3

\- MVVM

\- Room

\- Retrofit

\- Hilt

\- Coroutines  Flow



\### Backend

\- Python

\- FastAPI

\- Pydantic

\- SQLAlchemy

\- PostgreSQL



\### IA

\- API OpenAI

\- Tool Calling

\- LangGraph dans une phase ultérieure



\## Règles de développement



1\. Respecter l'architecture existante.

2\. Développer progressivement.

3\. Ne pas modifier plusieurs modules sans nécessité.

4\. Écrire des tests.

5\. Vérifier la compilation.

6\. Expliquer les modifications réalisées.

7\. Ne jamais inventer une fonctionnalité.

8\. Ne jamais exposer de clé API.

9\. Ne pas supprimer du code sans justification.

10\. Demander confirmation avant les opérations

&#x20;   destructrices.

11\. À la fin de chaque sprint, fournir une **procédure de test** claire

&#x20;   (commandes à lancer, résultats attendus) permettant de vérifier

&#x20;   ce qui a été réalisé.



\## Méthode de travail



Pour chaque fonctionnalité 



1\. Analyser le besoin.

2\. Proposer une approche technique.

3\. Identifier les fichiers concernés.

4\. Attendre validation si le changement est important.

5\. Implémenter.

6\. Tester.

7\. Présenter un compte rendu.

