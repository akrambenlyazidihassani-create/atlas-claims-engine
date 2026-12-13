# Atlas Claims Engine — Java Spring Boot + Angular + Kafka

![Java 17](https://img.shields.io/badge/Java-17-orange)
![Spring Boot 3](https://img.shields.io/badge/Spring%20Boot-3.3-brightgreen)
![Angular 17](https://img.shields.io/badge/Angular-17-dd0031)
![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-Event%20Driven-231F20)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED)

Plateforme de gestion et suivi temps réel des dossiers de sinistres & remboursements (Assurance / Banque), conçue avec une architecture **Spring Boot 3**, **Angular TypeScript**, **PostgreSQL** et **Apache Kafka**.

## Architecture

```mermaid
flowchart LR
    UI["Angular 17 Dashboard\n(TypeScript + RxJS)"] -->|REST / JSON| API["Spring Boot 3 API\n(ClaimController + ClaimService)"]
    API -->|JPA / Hibernate| DB["PostgreSQL 16"]
    API -->|Publish Events| K["Apache Kafka\n(topic: claims.status.changed)"]
```

## Fonctionnalités clés
- **CRUD & Workflow métier des dossiers :** `SUBMITTED` → `UNDER_REVIEW` → `APPROVED` / `REJECTED` → `PAID`.
- **Architecture événementielle Kafka :** émission d'un événement JSON sur `claims.status.changed` à chaque transition.
- **Documentation OpenAPI / Swagger :** exposée sur `/swagger-ui.html`.
- **Dashboard Angular 17 Standalone :** filtrage par statut, KPI temps réel et mise à jour de statut en un clic.
- **Qualité & CI/CD :** tests unitaires **JUnit 5 / Mockito** + pipeline **GitHub Actions** + **Docker Compose**.

## Démarrage rapide (Docker)

```bash
docker compose up --build
```

- **Backend API :** `http://localhost:8080/api/claims`
- **Swagger UI :** `http://localhost:8080/swagger-ui.html`
- **Frontend Angular :** `http://localhost:4200`

## Auteur
**Akram Benlyazidi Hassani** — Ingénieur d'État IT (EMSI) · [LinkedIn](https://www.linkedin.com/in/akram-benlyazidihassani-639820455/) · [GitHub](https://github.com/akrambenlyazidihassani-create)
