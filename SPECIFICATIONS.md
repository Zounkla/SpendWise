\# SpendWise

\## Cahier des charges – Spécifications fonctionnelles et techniques



\*\*Version :\*\* 1.0  

\*\*Statut :\*\* Document de référence initial  

\*\*Type de projet :\*\* Application mobile Android avec assistant IA agentique  

\*\*Langue principale :\*\* Français  

\*\*Plateforme cible :\*\* Android  

\*\*Devise par défaut :\*\* EUR (€)



\---



\# 1. Présentation du projet



\## 1.1. Contexte



SpendWise est une application mobile Android de gestion et de suivi des dépenses personnelles intégrant un assistant intelligent basé sur l'intelligence artificielle.



L'objectif est de permettre à un utilisateur de suivre facilement ses dépenses quotidiennes, de comprendre ses habitudes de consommation et de gérer ses budgets.



L'application doit proposer deux modes d'interaction complémentaires :



\- Une interface graphique classique permettant de gérer manuellement les dépenses.

\- Un assistant conversationnel IA permettant d'interagir avec les données en langage naturel.



L'assistant ne doit pas être un simple chatbot. Il doit être capable d'utiliser des outils métier, d'interroger les données de l'application, de réaliser des analyses et d'effectuer certaines actions après validation de l'utilisateur.



\## 1.2. Objectifs principaux



Les objectifs de SpendWise sont les suivants :



1\. Simplifier la saisie des dépenses quotidiennes.

2\. Centraliser l'ensemble des dépenses personnelles.

3\. Visualiser facilement les habitudes de consommation.

4\. Définir et suivre des budgets mensuels.

5\. Permettre une interaction naturelle avec les données grâce à l'IA.

6\. Automatiser certaines tâches de gestion.

7\. Fournir des analyses personnalisées basées sur les dépenses enregistrées.



\## 1.3. Public cible



L'application est destinée aux personnes souhaitant :



\- Suivre leurs dépenses personnelles.

\- Mieux comprendre leurs habitudes de consommation.

\- Respecter un budget mensuel.

\- Identifier les catégories de dépenses les plus importantes.

\- Simplifier la gestion quotidienne de leur argent.



\## 1.4. Principes directeurs



L'application doit respecter les principes suivants :



\- \*\*Simplicité :\*\* l'ajout d'une dépense doit être rapide.

\- \*\*Lisibilité :\*\* les informations financières doivent être compréhensibles.

\- \*\*Fiabilité :\*\* les calculs doivent être réalisés par le backend ou des fonctions métier déterministes, jamais approximés par le LLM.

\- \*\*Transparence :\*\* les actions de l'agent doivent être compréhensibles.

\- \*\*Sécurité :\*\* les données personnelles et financières doivent être protégées.

\- \*\*Contrôle utilisateur :\*\* l'utilisateur conserve le contrôle des opérations réalisées par l'agent.



\---



\# 2. Périmètre fonctionnel



\## 2.1. Fonctionnalités incluses dans le MVP



La première version de SpendWise doit proposer :



| ID | Fonctionnalité | Priorité |

|---|---|---|

| F01 | Gestion des dépenses | Haute |

| F02 | Gestion des catégories | Haute |

| F03 | Tableau de bord | Haute |

| F04 | Historique des dépenses | Haute |

| F05 | Gestion des budgets | Haute |

| F06 | Assistant conversationnel IA | Haute |

| F07 | Ajout de dépenses en langage naturel | Haute |

| F08 | Consultation des statistiques par IA | Haute |

| F09 | Validation des actions de l'agent | Haute |

| F10 | Paramètres utilisateur | Moyenne |

| F11 | Analyse des habitudes de dépenses | Moyenne |

| F12 | Notifications et alertes | Moyenne |



\## 2.2. Fonctionnalités hors périmètre initial



Les fonctionnalités suivantes ne seront pas développées dans le MVP :



\- Connexion aux comptes bancaires.

\- Synchronisation automatique des transactions bancaires.

\- Paiements depuis l'application.

\- Gestion de portefeuilles d'investissement.

\- Gestion multi-utilisateurs.

\- Gestion de comptes familiaux.

\- Reconnaissance automatique de tickets de caisse par OCR.

\- Application iOS.

\- Gestion de plusieurs devises dans une même période budgétaire.



Ces fonctionnalités pourront être envisagées dans de futures versions.



\---



\# 3. Utilisateurs et authentification



\## 3.1. Gestion des utilisateurs



Pour le MVP, l'application sera conçue pour un utilisateur personnel.



Les données devront néanmoins être associées à un identifiant utilisateur afin de permettre une évolution vers une architecture multi-utilisateurs.



Un profil utilisateur devra contenir :



\- Identifiant unique.

\- Nom d'affichage facultatif.

\- Adresse email facultative.

\- Devise préférée.

\- Langue.

\- Fuseau horaire.

\- Date de création du profil.



\## 3.2. Authentification



Deux approches sont envisageables :



\*\*MVP :\*\*

\- Profil local créé lors de la première utilisation.

\- Identifiant utilisateur généré automatiquement.

\- Aucun système de connexion externe obligatoire.



\*\*Évolution :\*\*

\- Authentification sécurisée.

\- Connexion par email.

\- Récupération du compte.

\- Synchronisation entre appareils.



Les identifiants techniques ne doivent jamais être considérés comme un mécanisme d'authentification sécurisé dans une version multi-utilisateurs.



\---



\# 4. Spécifications fonctionnelles



\# 4.1. Tableau de bord



\## Objectif



Le tableau de bord constitue l'écran d'accueil de SpendWise.



Il doit permettre à l'utilisateur de visualiser rapidement sa situation financière sur une période donnée.



\## Informations affichées



\### Indicateurs principaux



\- Total des dépenses du mois en cours.

\- Nombre de dépenses enregistrées.

\- Budget mensuel total.

\- Montant restant disponible.

\- Évolution des dépenses par rapport au mois précédent.



\### Graphiques



L'écran doit proposer :



1\. Un graphique de répartition des dépenses par catégorie.

2\. Un graphique d'évolution des dépenses dans le temps.

3\. Une comparaison entre dépenses réelles et budgets.



\### Dépenses récentes



Afficher les cinq dernières dépenses avec :



\- Description.

\- Montant.

\- Catégorie.

\- Date.

\- Icône associée.



\## Interactions



L'utilisateur doit pouvoir :



\- Changer la période consultée.

\- Accéder à l'historique complet.

\- Accéder aux détails d'une catégorie.

\- Ajouter rapidement une dépense.

\- Ouvrir l'assistant IA.



\## Règles métier



\- La période par défaut est le mois calendaire courant.

\- Les dépenses supprimées ne doivent plus être incluses dans les statistiques.

\- Les remboursements doivent être distingués des dépenses classiques.

\- Les montants doivent être calculés à partir des données enregistrées en base.



\---



\# 4.2. Gestion des dépenses



\## Objectif



Permettre à l'utilisateur d'enregistrer, consulter, modifier et supprimer ses dépenses.



\## Création d'une dépense



Une dépense doit comporter les informations suivantes :



| Champ | Type | Obligatoire |

|---|---|---|

| Identifiant | UUID | Oui |

| Montant | Decimal | Oui |

| Description | String | Oui |

| Catégorie | UUID | Oui |

| Date | DateTime | Oui |

| Moyen de paiement | Enum | Non |

| Notes | String | Non |

| Origine | Enum | Oui |

| Date de création | DateTime | Oui |

| Date de modification | DateTime | Oui |



L'origine permet de distinguer :



\- Une saisie manuelle.

\- Une saisie effectuée par l'agent IA.

\- Une saisie issue d'une future intégration externe.



\## Règles de validation



\- Le montant doit être strictement positif.

\- Le montant doit respecter la précision monétaire définie.

\- Une description est obligatoire.

\- Une catégorie valide doit être associée à la dépense.

\- La date ne doit pas être invalide.

\- La devise doit être celle du profil utilisateur pour le MVP.



\## Modification d'une dépense



L'utilisateur doit pouvoir modifier :



\- Le montant.

\- La description.

\- La catégorie.

\- La date.

\- Le moyen de paiement.

\- Les notes.



La modification doit être persistée immédiatement après validation.



\## Suppression d'une dépense



La suppression doit nécessiter une confirmation.



L'application doit demander à l'utilisateur de confirmer avant toute suppression.



Les statistiques doivent être recalculées après suppression.



\---



\# 4.3. Gestion des catégories



\## Objectif



Organiser les dépenses par catégories afin de faciliter leur analyse.



\## Catégories initiales



Les catégories suivantes doivent être créées automatiquement :



| Catégorie | Icône indicative |

|---|---|

| Alimentation | Shopping basket |

| Restaurants | Utensils |

| Transport | Car |

| Logement | House |

| Santé | Heart pulse |

| Loisirs | Gamepad |

| Shopping | Shopping bag |

| Abonnements | Repeat |

| Voyages | Plane |

| Éducation | Graduation cap |

| Autres | Ellipsis |



\## Fonctionnalités



L'utilisateur doit pouvoir :



\- Consulter les catégories.

\- Créer une catégorie personnalisée.

\- Modifier le nom d'une catégorie.

\- Modifier son icône.

\- Choisir une couleur.

\- Consulter les dépenses associées.



\## Règles métier



\- Une dépense doit obligatoirement appartenir à une catégorie.

\- Une catégorie utilisée ne doit pas être supprimée sans traitement des dépenses associées.

\- En cas de suppression d'une catégorie, l'utilisateur doit pouvoir réaffecter ses dépenses à une autre catégorie.



\---



\# 4.4. Historique des dépenses



\## Objectif



Permettre de consulter l'ensemble des dépenses enregistrées.



\## Présentation



Les dépenses doivent être regroupées chronologiquement.



L'affichage doit comprendre :



\- Date.

\- Description.

\- Catégorie.

\- Montant.



\## Filtres



L'utilisateur doit pouvoir filtrer les dépenses selon :



\- Une période.

\- Une catégorie.

\- Un montant minimum.

\- Un montant maximum.

\- Un moyen de paiement.



\## Recherche



Une recherche textuelle doit permettre de retrouver une dépense à partir de sa description.



\## Tri



Les dépenses doivent pouvoir être triées :



\- De la plus récente à la plus ancienne.

\- De la plus ancienne à la plus récente.

\- Du montant le plus élevé au plus faible.

\- Du montant le plus faible au plus élevé.



\---



\# 4.5. Gestion des budgets



\## Objectif



Permettre à l'utilisateur de définir des limites de dépenses.



\## Types de budgets



Deux types de budgets doivent être proposés :



1\. Budget global mensuel.

2\. Budget mensuel par catégorie.



\## Informations d'un budget



\- Identifiant.

\- Montant limite.

\- Catégorie éventuelle.

\- Période de validité.

\- Date de création.

\- Date de modification.



\## Fonctionnalités



L'utilisateur doit pouvoir :



\- Créer un budget.

\- Modifier un budget.

\- Supprimer un budget.

\- Consulter le montant consommé.

\- Consulter le montant restant.

\- Visualiser le pourcentage utilisé.



\## Calcul du budget



Pourcentage consommé :



`(Dépenses enregistrées / Budget défini) × 100`



Montant restant :



`Budget défini - Dépenses enregistrées`



Le montant restant peut être négatif lorsque le budget est dépassé.



\## Alertes



L'application doit pouvoir signaler :



\- 50 % du budget consommé.

\- 80 % du budget consommé.

\- 100 % du budget consommé.

\- Dépassement du budget.



Les seuils devront être configurables dans une future version.



\---



\# 4.6. Assistant conversationnel IA



\## Objectif



L'assistant SpendWise AI constitue la principale fonctionnalité différenciante du produit.



Il doit permettre à l'utilisateur de piloter son application en langage naturel.



L'interface doit proposer une conversation similaire à celle d'un assistant IA classique.



\## Exemples de demandes



\### Enregistrement



« J'ai dépensé 35 € au restaurant ce midi. »



L'agent doit :



1\. Identifier le montant.

2\. Extraire la description.

3\. Identifier la date.

4\. Déterminer la catégorie probable.

5\. Préparer une dépense structurée.

6\. Demander confirmation.

7\. Enregistrer la dépense après confirmation.



\### Consultation



« Combien ai-je dépensé en restaurants ce mois-ci ? »



L'agent doit :



1\. Comprendre la période.

2\. Identifier la catégorie.

3\. Interroger les données.

4\. Calculer le total.

5\. Présenter le résultat.



\### Analyse



« Quelles sont mes trois catégories de dépenses les plus importantes ? »



L'agent doit :



1\. Récupérer les dépenses de la période.

2\. Regrouper les dépenses par catégorie.

3\. Trier les résultats.

4\. Présenter les trois premières catégories.



\### Comparaison



« Compare mes dépenses de novembre et octobre. »



L'agent doit :



1\. Récupérer les données des deux mois.

2\. Calculer les totaux.

3\. Calculer les différences absolues.

4\. Calculer les évolutions en pourcentage.

5\. Générer une synthèse compréhensible.



\### Modification



« Change la dépense de 35 € au restaurant en 32 €. »



L'agent doit :



1\. Rechercher la dépense concernée.

2\. Vérifier qu'une seule dépense correspond.

3\. Préparer la modification.

4\. Demander confirmation.

5\. Effectuer la modification après validation.



\## Capacités conversationnelles



L'assistant doit pouvoir :



\- Comprendre le français courant.

\- Gérer des formulations imprécises.

\- Demander des précisions lorsque nécessaire.

\- Conserver le contexte d'une conversation.

\- Expliquer les actions réalisées.

\- Présenter les résultats de manière structurée.



\## Gestion des ambiguïtés



Si l'utilisateur indique :



« J'ai dépensé 30 € hier. »



L'agent doit demander une précision concernant la description ou la catégorie si elle est nécessaire.



Il ne doit jamais inventer des informations manquantes.



Si plusieurs dépenses correspondent à une demande de modification ou de suppression, l'agent doit demander à l'utilisateur de choisir la bonne dépense.



\---



\# 4.7. Agentification et Tool Calling



\## Objectif



L'assistant doit être capable de décider quels outils métier utiliser en fonction de la demande.



Le LLM ne doit pas manipuler directement la base de données.



Il doit passer par des outils exposés par le backend.



\## Outils disponibles



\### add\_expense



Permet de préparer ou créer une dépense.



Paramètres :

\- amount

\- description

\- category\_id

\- date

\- payment\_method

\- notes



Retour :

\- Identifiant de la dépense.

\- Statut.

\- Informations enregistrées.



\### get\_expenses



Permet de consulter les dépenses.



Paramètres :

\- start\_date

\- end\_date

\- category\_id

\- min\_amount

\- max\_amount

\- search



Retour :

\- Liste des dépenses correspondantes.



\### update\_expense



Permet de modifier une dépense existante.



Paramètres :

\- expense\_id

\- Champs à modifier.



Retour :

\- Dépense modifiée.

\- Statut de l'opération.



\### delete\_expense



Permet de supprimer une dépense.



Paramètres :

\- expense\_id



Retour :

\- Statut de suppression.



\### get\_statistics



Permet de récupérer des statistiques.



Paramètres :

\- start\_date

\- end\_date

\- group\_by



Valeurs possibles pour group\_by :

\- category

\- day

\- week

\- month



Retour :

\- Total des dépenses.

\- Nombre de dépenses.

\- Répartition.

\- Moyennes calculées.



\### get\_budget



Permet de consulter les budgets.



Paramètres :

\- category\_id facultatif

\- period



Retour :

\- Budget défini.

\- Montant consommé.

\- Montant restant.

\- Pourcentage consommé.



\### create\_budget



Permet de préparer la création d'un budget.



Paramètres :

\- amount

\- category\_id facultatif

\- period



La création devra être soumise à confirmation.



\## Règles de fonctionnement



L'agent doit respecter les principes suivants :



1\. Ne jamais inventer de dépenses.

2\. Ne jamais inventer de statistiques.

3\. Utiliser les outils pour récupérer les informations.

4\. Ne jamais calculer des statistiques financières à partir d'une simple estimation du LLM.

5\. Demander confirmation avant toute opération de création, modification ou suppression.

6\. Vérifier les autorisations avant chaque opération.

7\. Présenter un résumé de l'action avant validation.

8\. Ne pas considérer une action comme réussie avant confirmation du backend.



\## Architecture de l'agent



L'agent doit suivre le processus suivant :



1\. Réception du message utilisateur.

2\. Analyse de l'intention.

3\. Extraction des informations.

4\. Identification des outils nécessaires.

5\. Appel des outils.

6\. Récupération des résultats.

7\. Analyse des résultats.

8\. Génération de la réponse.

9\. Demande de confirmation si une opération modifie les données.



Le backend doit gérer le cycle de vie des opérations nécessitant une confirmation.



\## Validation humaine



Les opérations suivantes doivent nécessiter une validation explicite :



\- Création d'une dépense.

\- Modification d'une dépense.

\- Suppression d'une dépense.

\- Création d'un budget.

\- Modification d'un budget.

\- Suppression d'un budget.



Les opérations de lecture et d'analyse peuvent être réalisées directement.



La confirmation doit être associée à une opération précise, à un utilisateur et à une durée de validité limitée.



Une confirmation expirée ne doit pas permettre d'exécuter une action.



\---



\# 4.8. Analyse intelligente des dépenses



\## Objectif



Permettre à l'assistant de produire des analyses à partir de l'historique des dépenses.



\## Analyses attendues



\- Catégories les plus coûteuses.

\- Évolution des dépenses mensuelles.

\- Comparaison entre périodes.

\- Dépenses récurrentes.

\- Identification des catégories dont les dépenses augmentent.

\- Analyse du respect des budgets.



\## Exemple



L'utilisateur demande :



« Analyse mes dépenses du mois. »



L'agent peut répondre avec :



\- Total des dépenses.

\- Catégorie principale.

\- Comparaison avec le mois précédent.

\- Dépenses les plus importantes.

\- Éventuelles observations.



Les observations doivent être basées sur les données réellement disponibles.



L'agent doit distinguer les constats factuels des suggestions.



\---



\# 4.9. Notifications



\## Objectif



Informer l'utilisateur de certains événements liés à ses budgets.



\## Notifications prévues



\- Seuil de budget atteint.

\- Budget dépassé.

\- Récapitulatif périodique des dépenses.



\## Contraintes



\- Les notifications doivent être configurables.

\- L'utilisateur doit pouvoir les désactiver.

\- Les notifications ne doivent pas contenir de données financières sensibles sur l'écran verrouillé par défaut.



\---



\# 4.10. Paramètres



L'écran des paramètres doit permettre de gérer :



\- Nom d'affichage.

\- Devise.

\- Langue.

\- Préférences de notifications.

\- Préférences de confidentialité.

\- Historique des conversations.

\- Suppression des données locales.

\- Informations sur l'application.



\---



\# 5. Parcours utilisateurs



\## 5.1. Première utilisation



1\. L'utilisateur ouvre SpendWise.

2\. L'application initialise son profil local.

3\. Les catégories par défaut sont créées.

4\. L'utilisateur découvre le tableau de bord.

5\. Une invitation lui propose d'enregistrer sa première dépense.



\## 5.2. Ajout manuel d'une dépense



1\. L'utilisateur appuie sur le bouton d'ajout.

2\. Le formulaire s'ouvre.

3\. Il saisit le montant.

4\. Il saisit une description.

5\. Il sélectionne une catégorie.

6\. Il valide.

7\. La dépense est enregistrée.

8\. Le tableau de bord est actualisé.



\## 5.3. Ajout par IA



1\. L'utilisateur ouvre l'assistant.

2\. Il décrit sa dépense.

3\. L'agent analyse le message.

4\. Il identifie les informations.

5\. Il prépare une opération.

6\. Il affiche un récapitulatif.

7\. L'utilisateur confirme.

8\. Le backend enregistre la dépense.

9\. L'assistant confirme le résultat.



\## 5.4. Consultation des dépenses par IA



1\. L'utilisateur pose une question.

2\. L'agent identifie la période et les critères.

3\. Il appelle get\_expenses ou get\_statistics.

4\. Le backend récupère les données.

5\. Le résultat est retourné à l'agent.

6\. L'assistant formule une réponse.



\---



\# 6. Spécifications UX/UI



\## 6.1. Direction artistique



SpendWise doit adopter un design :



\- Moderne.

\- Minimaliste.

\- Élégant.

\- Inspiré des applications bancaires contemporaines.

\- Lisible et accessible.



\## 6.2. Identité visuelle



Le design doit utiliser :



\- Une palette de couleurs sobre.

\- Des couleurs distinctes pour les catégories.

\- Une typographie claire.

\- Des graphiques simples.

\- Des cartes d'information.

\- Des icônes cohérentes.



Les couleurs ne doivent pas être le seul moyen de transmettre une information.



\## 6.3. Navigation



La navigation principale doit comprendre quatre onglets :



1\. Accueil.

2\. Historique.

3\. Budgets.

4\. Assistant IA.



Les paramètres seront accessibles depuis l'écran d'accueil ou le profil.



\## 6.4. Écrans à développer



| ID | Écran | Description |

|---|---|---|

| UI01 | Dashboard | Vue générale des dépenses |

| UI02 | Historique | Liste des dépenses |

| UI03 | Détail dépense | Consultation d'une dépense |

| UI04 | Ajout dépense | Formulaire de création |

| UI05 | Modification dépense | Formulaire de modification |

| UI06 | Catégories | Gestion des catégories |

| UI07 | Budgets | Vue générale des budgets |

| UI08 | Détail budget | Suivi d'un budget |

| UI09 | Assistant IA | Interface conversationnelle |

| UI10 | Confirmation | Validation d'une action |

| UI11 | Paramètres | Configuration utilisateur |



\## 6.5. États des interfaces



Chaque écran doit gérer :



\- État de chargement.

\- État normal.

\- État vide.

\- État d'erreur.

\- État hors connexion lorsque pertinent.



L'application ne doit jamais présenter un écran vide sans explication.



\---



\# 7. Architecture technique



\## 7.1. Vue d'ensemble



L'application sera composée de deux applications indépendantes :



1\. Une application Android native développée en Kotlin.

2\. Un backend Python responsable de la logique métier et de l'orchestration IA.



Architecture cible :



```text

┌─────────────────────────────────────┐

│          ANDROID APPLICATION        │

│                                     │

│  Jetpack Compose                    │

│       │                             │

│  ViewModel / MVVM                   │

│       │                             │

│  Repository                         │

│       │                             │

│  Room Database                      │

│       │                             │

│  Retrofit / HTTP Client             │

└───────────────┬─────────────────────┘

&#x20;               │

&#x20;               │ HTTPS / REST

&#x20;               │

┌───────────────▼─────────────────────┐

│             BACKEND                 │

│                                     │

│  FastAPI                            │

│       │                             │

│  Authentication / Authorization     │

│       │                             │

│  Business Services                  │

│       │                             │

│  Agent Orchestrator                 │

│       │                             │

│  Tool Calling                       │

│       │                             │

│  OpenAI API                         │

│       │                             │

│  PostgreSQL                         │

└─────────────────────────────────────┘

```



\## 7.2. Android



\### Technologies



\- Kotlin.

\- Android Studio.

\- Jetpack Compose.

\- Material Design 3.

\- MVVM.

\- Kotlin Coroutines.

\- Kotlin Flow.

\- Room.

\- Retrofit.

\- Hilt.

\- Navigation Compose.



\### Responsabilités



L'application Android doit gérer :



\- L'affichage.

\- La navigation.

\- Les interactions utilisateur.

\- La validation des formulaires.

\- Le stockage local.

\- La synchronisation avec le backend.

\- L'affichage des réponses IA.



L'application ne doit pas contenir la clé API du fournisseur IA.



\## 7.3. Backend



\### Technologies



\- Python.

\- FastAPI.

\- Pydantic.

\- SQLAlchemy.

\- Alembic.

\- PostgreSQL.

\- API OpenAI.



\### Responsabilités



Le backend doit gérer :



\- Les utilisateurs.

\- Les dépenses.

\- Les catégories.

\- Les budgets.

\- Les statistiques.

\- Les conversations.

\- L'orchestration de l'agent.

\- L'exécution des outils.

\- Les validations humaines.

\- Les contrôles de sécurité.



\## 7.4. Architecture modulaire du backend



```text

backend/

│

├── app/

│   │

│   ├── main.py

│   │

│   ├── api/

│   │   ├── routes/

│   │   │   ├── expenses.py

│   │   │   ├── categories.py

│   │   │   ├── budgets.py

│   │   │   ├── statistics.py

│   │   │   └── assistant.py

│   │

│   ├── models/

│   │   ├── user.py

│   │   ├── expense.py

│   │   ├── category.py

│   │   ├── budget.py

│   │   └── conversation.py

│   │

│   ├── schemas/

│   │

│   ├── repositories/

│   │

│   ├── services/

│   │   ├── expense\_service.py

│   │   ├── budget\_service.py

│   │   ├── statistics\_service.py

│   │   └── category\_service.py

│   │

│   ├── agent/

│   │   ├── orchestrator.py

│   │   ├── prompts.py

│   │   ├── tools.py

│   │   └── confirmation.py

│   │

│   ├── core/

│   │   ├── config.py

│   │   ├── security.py

│   │   └── database.py

│   │

│   └── tests/

│

├── migrations/

├── requirements.txt

├── .env.example

└── README.md

```



\## 7.5. Architecture Android



```text

android/

│

└── app/

&#x20;   │

&#x20;   └── src/main/java/

&#x20;       │

&#x20;       └── com/spendwise/

&#x20;           │

&#x20;           ├── data/

&#x20;           │   ├── local/

&#x20;           │   ├── remote/

&#x20;           │   ├── repository/

&#x20;           │   └── model/

&#x20;           │

&#x20;           ├── domain/

&#x20;           │   ├── model/

&#x20;           │   ├── repository/

&#x20;           │   └── usecase/

&#x20;           │

&#x20;           ├── presentation/

&#x20;           │   ├── dashboard/

&#x20;           │   ├── expenses/

&#x20;           │   ├── budgets/

&#x20;           │   ├── assistant/

&#x20;           │   └── settings/

&#x20;           │

&#x20;           ├── navigation/

&#x20;           ├── di/

&#x20;           └── MainActivity.kt

```



Cette organisation devra rester simple et ne pas introduire de complexité inutile dans le MVP.



\---



\# 8. Modèle de données



\## 8.1. User



| Champ | Type |

|---|---|

| id | UUID |

| display\_name | String |

| email | String nullable |

| currency | String |

| locale | String |

| timezone | String |

| created\_at | DateTime |



\## 8.2. Expense



| Champ | Type |

|---|---|

| id | UUID |

| user\_id | UUID |

| amount | Decimal |

| currency | String |

| description | String |

| category\_id | UUID |

| date | DateTime |

| payment\_method | String nullable |

| notes | String nullable |

| source | String |

| created\_at | DateTime |

| updated\_at | DateTime |



\## 8.3. Category



| Champ | Type |

|---|---|

| id | UUID |

| user\_id | UUID nullable |

| name | String |

| icon | String |

| color | String |

| is\_default | Boolean |

| created\_at | DateTime |



\## 8.4. Budget



| Champ | Type |

|---|---|

| id | UUID |

| user\_id | UUID |

| category\_id | UUID nullable |

| amount | Decimal |

| currency | String |

| period | String |

| start\_date | Date |

| end\_date | Date |

| created\_at | DateTime |

| updated\_at | DateTime |



\## 8.5. Conversation



| Champ | Type |

|---|---|

| id | UUID |

| user\_id | UUID |

| title | String |

| created\_at | DateTime |

| updated\_at | DateTime |



\## 8.6. Message



| Champ | Type |

|---|---|

| id | UUID |

| conversation\_id | UUID |

| role | String |

| content | Text |

| created\_at | DateTime |

| metadata | JSON nullable |



\## 8.7. PendingAction



Cette entité permet de gérer les actions de l'agent en attente de confirmation.



| Champ | Type |

|---|---|

| id | UUID |

| user\_id | UUID |

| action\_type | String |

| payload | JSON |

| status | String |

| expires\_at | DateTime |

| created\_at | DateTime |

| confirmed\_at | DateTime nullable |



Statuts possibles :



\- PENDING.

\- CONFIRMED.

\- REJECTED.

\- EXPIRED.

\- EXECUTED.

\- FAILED.



\---



\# 9. Spécifications API



Les endpoints doivent être versionnés avec le préfixe `/api/v1`.



\## 9.1. Dépenses



| Méthode | Endpoint | Description |

|---|---|---|

| GET | /expenses | Liste des dépenses |

| GET | /expenses/{id} | Détail d'une dépense |

| POST | /expenses | Création |

| PUT | /expenses/{id} | Modification |

| DELETE | /expenses/{id} | Suppression |



\## 9.2. Catégories



| Méthode | Endpoint | Description |

|---|---|---|

| GET | /categories | Liste |

| POST | /categories | Création |

| PUT | /categories/{id} | Modification |

| DELETE | /categories/{id} | Suppression |



\## 9.3. Budgets



| Méthode | Endpoint | Description |

|---|---|---|

| GET | /budgets | Liste |

| GET | /budgets/{id} | Détail |

| POST | /budgets | Création |

| PUT | /budgets/{id} | Modification |

| DELETE | /budgets/{id} | Suppression |



\## 9.4. Statistiques



| Méthode | Endpoint | Description |

|---|---|---|

| GET | /statistics/overview | Vue générale |

| GET | /statistics/categories | Répartition |

| GET | /statistics/evolution | Évolution |

| GET | /statistics/comparison | Comparaison |



\## 9.5. Assistant



| Méthode | Endpoint | Description |

|---|---|---|

| POST | /assistant/chat | Envoyer un message |

| GET | /assistant/conversations | Liste des conversations |

| GET | /assistant/conversations/{id} | Historique |

| DELETE | /assistant/conversations/{id} | Suppression |



\## 9.6. Confirmation



| Méthode | Endpoint | Description |

|---|---|---|

| GET | /actions/{id} | Consulter une action |

| POST | /actions/{id}/confirm | Confirmer |

| POST | /actions/{id}/reject | Refuser |



Les opérations doivent vérifier l'identité de l'utilisateur et son droit d'accès à chaque ressource.



\---



\# 10. Sécurité et confidentialité



\## 10.1. Protection des données



Les données financières sont considérées comme sensibles.



L'application doit respecter les principes suivants :



\- Ne pas exposer les données d'un utilisateur à un autre.

\- Ne pas stocker de clé API dans l'application Android.

\- Utiliser HTTPS pour les communications.

\- Protéger les secrets dans des variables d'environnement.

\- Valider les données côté backend.

\- Limiter les informations personnelles transmises au modèle IA.

\- Ne pas enregistrer les secrets dans les logs.

\- Prévoir la suppression des données utilisateur.



\## 10.2. Protection de l'agent



L'agent doit être considéré comme un composant non fiable.



Il ne doit pas :



\- Exécuter du code arbitraire.

\- Accéder directement à la base de données.

\- Exécuter des requêtes SQL générées librement.

\- Modifier des données sans contrôle métier.

\- Accéder aux données d'un autre utilisateur.

\- Exécuter une action non autorisée.



Les outils doivent être limités à des fonctions métier prédéfinies.



Les données provenant des conversations ne doivent jamais pouvoir remplacer les instructions système de l'agent.



\## 10.3. Validation des opérations



Les opérations d'écriture doivent être exécutées par le backend après validation explicite.



La validation doit être liée à :



\- Une action identifiée.

\- Un utilisateur authentifié.

\- Un contenu précis.

\- Une date d'expiration.



Le backend doit recalculer les données sensibles et ne pas faire confiance à une confirmation contenant un montant ou un identifiant arbitraire.



\## 10.4. Confidentialité



L'utilisateur doit pouvoir :



\- Consulter ses données.

\- Supprimer ses conversations.

\- Supprimer ses dépenses.

\- Supprimer son profil et les données associées.



La politique de conservation des données envoyées au fournisseur IA doit être documentée.



\---



\# 11. Exigences non fonctionnelles



\## 11.1. Performance



Objectifs indicatifs :



\- Ouverture du tableau de bord : moins de 2 secondes sur un appareil compatible.

\- Enregistrement local d'une dépense : moins de 500 ms.

\- Réponse des API métier : moins de 1 seconde dans des conditions normales.

\- Réponse IA : objectif de quelques secondes, variable selon le modèle et les appels d'outils.



Les délais IA ne doivent pas bloquer l'interface.



\## 11.2. Fiabilité



\- Gestion des erreurs réseau.

\- Gestion des erreurs serveur.

\- Gestion des erreurs du fournisseur IA.

\- Prévention des doublons lors des tentatives de réémission.

\- Validation des données avant enregistrement.

\- Transactions de base de données lorsque nécessaire.



\## 11.3. Maintenabilité



Le code doit :



\- Respecter les conventions Kotlin et Python.

\- Être organisé par responsabilités.

\- Éviter la duplication.

\- Utiliser des composants réutilisables.

\- Disposer de tests automatisés.

\- Documenter les interfaces entre modules.



\## 11.4. Accessibilité



\- Textes lisibles.

\- Contrastes suffisants.

\- Zones tactiles adaptées.

\- Descriptions accessibles pour les icônes.

\- Compatibilité avec les fonctions d'accessibilité Android.



\## 11.5. Disponibilité



L'application doit rester utilisable pour consulter et saisir des dépenses locales lorsque le réseau est indisponible.



Les fonctionnalités IA nécessiteront une connexion Internet.



Une stratégie de synchronisation devra être définie pour éviter les conflits entre les données locales et celles du backend.



\---



\# 12. Tests et validation



\## 12.1. Tests unitaires Android



Tester notamment :



\- Calcul des totaux.

\- Calcul des budgets.

\- Validation des formulaires.

\- Conversion des dates.

\- Filtrage des dépenses.

\- Gestion des catégories.



\## 12.2. Tests backend



Tester :



\- Création d'une dépense.

\- Modification.

\- Suppression.

\- Consultation.

\- Statistiques.

\- Gestion des budgets.

\- Gestion des autorisations.

\- Validation des actions.



\## 12.3. Tests de l'agent



Scénarios à couvrir :



| Scénario | Résultat attendu |

|---|---|

| « J'ai dépensé 20 € au restaurant » | Préparation d'une dépense |

| « Combien ai-je dépensé ce mois-ci ? » | Appel des statistiques |

| « Compare les deux derniers mois » | Comparaison des périodes |

| « Supprime ma dernière dépense » | Identification et confirmation |

| « Modifie mon budget restaurant » | Identification du budget et confirmation |

| Montant manquant | Demande de précision |

| Plusieurs dépenses similaires | Demande de clarification |

| Action expirée | Refus de l'exécution |



\## 12.4. Tests de sécurité



\- Vérifier l'isolation des données.

\- Vérifier les droits d'accès aux ressources.

\- Tester les actions expirées.

\- Tester les tentatives de confirmation non autorisées.

\- Vérifier l'absence de clés API dans l'application.

\- Tester les injections de prompt.

\- Vérifier que les outils ne peuvent pas dépasser leurs permissions.



\---



\# 13. Critères d'acceptation du MVP



Le MVP sera considéré comme fonctionnel lorsque les conditions suivantes seront réunies.



\## Gestion des dépenses



\- \[ ] L'utilisateur peut créer une dépense.

\- \[ ] L'utilisateur peut consulter ses dépenses.

\- \[ ] L'utilisateur peut modifier une dépense.

\- \[ ] L'utilisateur peut supprimer une dépense.

\- \[ ] Les données sont persistées.



\## Tableau de bord



\- \[ ] Le total mensuel est correct.

\- \[ ] La répartition par catégorie est correcte.

\- \[ ] L'historique est actualisé après modification.

\- \[ ] Les données sont cohérentes avec la base.



\## Budgets



\- \[ ] L'utilisateur peut créer un budget.

\- \[ ] L'utilisateur peut modifier un budget.

\- \[ ] Le montant consommé est correctement calculé.

\- \[ ] Le montant restant est correctement calculé.



\## Assistant IA



\- \[ ] L'utilisateur peut envoyer un message.

\- \[ ] L'agent comprend une demande simple.

\- \[ ] L'agent peut utiliser les outils métier.

\- \[ ] L'agent peut consulter les statistiques.

\- \[ ] L'agent peut préparer une dépense.

\- \[ ] Une validation est requise avant l'enregistrement.

\- \[ ] L'agent ne prétend pas avoir exécuté une action non confirmée.

\- \[ ] Les conversations peuvent être consultées.



\## Sécurité



\- \[ ] Les données sont isolées par utilisateur.

\- \[ ] Les clés API sont protégées.

\- \[ ] Les actions sont validées côté backend.

\- \[ ] Les erreurs sont correctement gérées.



\---



\# 14. Roadmap de développement



Le développement doit être organisé en sprints indépendants.



\## Sprint 0 – Initialisation



Objectifs :



\- Créer le dépôt Git.

\- Initialiser le projet Android.

\- Initialiser le backend FastAPI.

\- Configurer les environnements.

\- Définir les conventions de développement.

\- Préparer la documentation.



Livrable : structure technique fonctionnelle.



\## Sprint 1 – Fondations Android



Objectifs :



\- Configurer Jetpack Compose.

\- Configurer Navigation Compose.

\- Créer le thème graphique.

\- Créer la navigation principale.

\- Créer les écrans vides.



Livrable : application navigable.



\## Sprint 2 – Gestion des dépenses



Objectifs :



\- Définir les modèles.

\- Configurer Room.

\- Développer les formulaires.

\- Développer les opérations CRUD.

\- Afficher l'historique.



Livrable : application de suivi des dépenses locale.



\## Sprint 3 – Dashboard et budgets



Objectifs :



\- Calculer les totaux.

\- Ajouter les graphiques.

\- Ajouter les catégories.

\- Développer les budgets.

\- Afficher les indicateurs.



Livrable : application de suivi des dépenses complète sans IA.



\## Sprint 4 – Backend et synchronisation



Objectifs :



\- Développer les endpoints.

\- Configurer PostgreSQL.

\- Développer les services métier.

\- Connecter Android au backend.

\- Gérer les erreurs réseau.



Livrable : application connectée à son backend.



\## Sprint 5 – Assistant IA simple



Objectifs :



\- Configurer l'API OpenAI.

\- Développer l'interface conversationnelle.

\- Connecter le backend au modèle.

\- Ajouter la gestion des conversations.

\- Tester les premières interactions.



Livrable : assistant conversationnel fonctionnel.



\## Sprint 6 – Agent et outils



Objectifs :



\- Définir les outils métier.

\- Implémenter le Tool Calling.

\- Développer l'orchestrateur.

\- Ajouter les mécanismes de confirmation.

\- Tester les opérations.



Livrable : premier agent IA capable d'interagir avec les données.



\## Sprint 7 – Agentification avancée



Objectifs :



\- Ajouter la mémoire conversationnelle.

\- Ajouter la gestion de tâches multi-étapes.

\- Améliorer la gestion des erreurs.

\- Ajouter les analyses intelligentes.

\- Étudier l'intégration de LangGraph.



Livrable : agent IA plus autonome et robuste.



\## Sprint 8 – Qualité et finalisation



Objectifs :



\- Tests complets.

\- Corrections.

\- Optimisation.

\- Amélioration UX/UI.

\- Documentation.

\- Préparation d'une version de démonstration.



Livrable : version MVP finalisée.



\---



\# 15. Évolutions futures



Les évolutions suivantes pourront être étudiées après le MVP.



\## 15.1. Reconnaissance de tickets



L'utilisateur pourra photographier un ticket de caisse.



L'application pourra :

\- Extraire le montant.

\- Identifier la date.

\- Reconnaître le commerçant.

\- Proposer une catégorie.

\- Préparer une dépense.



\## 15.2. Import bancaire



Possibilité d'intégrer un fournisseur spécialisé pour importer automatiquement des transactions.



Cette fonctionnalité nécessitera une étude spécifique des contraintes de sécurité, de confidentialité et de réglementation.



\## 15.3. Agent proactif



L'agent pourra identifier des tendances et proposer des analyses périodiques.



Exemple :



« Tes dépenses de transport sont plus élevées ce mois-ci que le mois précédent. »



Ces observations devront être basées sur des données suffisantes et ne pas être présentées comme des certitudes lorsqu'elles ne le sont pas.



\## 15.4. Notifications intelligentes



\- Alertes personnalisées.

\- Récapitulatif hebdomadaire.

\- Suivi des budgets.

\- Détection de dépenses inhabituelles.



\## 15.5. Multi-agents



Une architecture multi-agents pourrait être étudiée avec plusieurs rôles :



\- Agent de saisie : extraction et catégorisation.

\- Agent analyste : analyse des dépenses.

\- Agent budget : suivi des budgets.

\- Agent coordinateur : orchestration des différents agents.



Cette architecture ne sera pertinente que si elle apporte une réelle valeur par rapport à un agent unique utilisant plusieurs outils.



\---



\# 16. Principes de développement avec un agent de code



Le projet sera développé avec l'aide d'un agent de programmation.



Les règles suivantes devront être respectées :



1\. L'agent de développement doit consulter ce cahier des charges avant toute implémentation.

2\. Le développement doit être progressif.

3\. Une fonctionnalité doit être terminée et testée avant de passer à la suivante.

4\. L'agent ne doit pas modifier arbitrairement l'architecture.

5\. Toute modification importante doit être expliquée.

6\. Les tests doivent être exécutés après chaque évolution.

7\. Le code doit être documenté lorsque nécessaire.

8\. Les dépendances doivent être justifiées.

9\. Aucun secret ne doit être ajouté au dépôt Git.

10\. Les décisions techniques importantes doivent être consignées.



\## Règle fondamentale



L'agent de développement ne doit jamais considérer qu'une fonctionnalité est terminée simplement parce que le code a été généré.



Une fonctionnalité est terminée lorsque :



\- Le code compile.

\- Les tests passent.

\- Le comportement attendu est vérifié.

\- Les erreurs potentielles sont prises en compte.

\- La documentation est actualisée si nécessaire.



\---



\# 17. Décisions techniques retenues



Pour éviter les ambiguïtés durant le développement, les choix initiaux suivants sont retenus comme base de travail.



| Sujet | Choix |

|---|---|

| Nom | SpendWise |

| Plateforme | Android |

| Langage mobile | Kotlin |

| UI | Jetpack Compose |

| Design | Material Design 3 personnalisé |

| Architecture mobile | MVVM |

| Stockage local | Room |

| Réseau | Retrofit |

| Backend | Python |

| Framework backend | FastAPI |

| Base de données serveur | PostgreSQL |

| ORM | SQLAlchemy |

| IA | API OpenAI |

| Agent | Tool Calling |

| Orchestration avancée | LangGraph en évolution |

| API | REST |

| Communication | HTTPS |

| Devise initiale | EUR |

| Langue initiale | Français |



Ces choix constituent une architecture de référence. Les changements devront être justifiés et documentés.



\---



\# 18. Définition du MVP final



La première version de SpendWise devra permettre à un utilisateur de :



1\. Ouvrir l'application Android.

2\. Consulter son tableau de bord.

3\. Ajouter manuellement une dépense.

4\. Consulter et modifier son historique.

5\. Organiser ses dépenses par catégories.

6\. Définir des budgets.

7\. Consulter des statistiques.

8\. Dialoguer avec un assistant IA.

9\. Ajouter une dépense en langage naturel.

10\. Interroger ses dépenses en langage naturel.

11\. Demander une analyse de ses habitudes.

12\. Valider les actions proposées par l'agent.



Le produit devra être utilisable sans l'assistant IA, celui-ci constituant une fonctionnalité complémentaire et non une dépendance obligatoire pour les opérations classiques.



\*\*Vision finale :\*\* SpendWise doit être une application mobile de gestion des dépenses simple et fiable, enrichie par un agent IA capable de comprendre les besoins de l'utilisateur, d'utiliser des outils métier et de l'aider à mieux comprendre ses habitudes financières tout en lui laissant le contrôle des décisions et des opérations.

