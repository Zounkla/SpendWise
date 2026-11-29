# SpendWise — Backend (FastAPI)

API backend de SpendWise. Voir `../ARCHITECTURE.md` pour l'architecture globale.

## Prérequis

- Python 3.11+
- PostgreSQL (optionnel au Sprint 0, requis dès le Sprint 4)

## Installation

> Sur Debian/Ubuntu (PEP 668), l'installation système est bloquée : utilise un **environnement virtuel**.

```bash
cd backend
python3 -m venv .venv
# Linux/macOS
source .venv/bin/activate
# Windows
.venv\Scripts\activate
pip install -r requirements.txt
cp .env.example .env   # puis renseigner les valeurs
```

## Lancer le serveur (dev)

```bash
uvicorn app.main:app --reload
```

## Tests

```bash
pytest
```

## Structure

```
backend/
├── app/
│   ├── __init__.py
│   ├── config.py      # settings (pydantic-settings)
│   ├── database.py    # engine SQLAlchemy + session
│   └── main.py        # FastAPI app + /health
├── tests/
│   ├── conftest.py
│   └── test_health.py
├── requirements.txt
└── .env.example