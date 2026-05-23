# Hibernate Relations & Data Layer

Deep-dive project exploring advanced Hibernate/JPA relationship mappings and optimized query strategies.

## Topics Covered

- **OneToMany & ManyToOne** — Author → Books relationship with cascade strategies
- **ManyToMany** — Books ↔ Genres with join table
- **Fetch Strategies** — LAZY vs EAGER loading to prevent N+1 problems
- **Entity Lifecycle** — Persistence, merge, detach, remove
- **JPQL Queries** — Optimized queries using JOIN FETCH
- **DAO Pattern** — Repository-based data access

## Entities

- **Author** — OneToMany → Books (cascade: ALL, orphanRemoval: true)
- **Book** — ManyToOne → Author, ManyToMany ↔ Genres
- **Genre** — ManyToMany ↔ Books

## Tech Stack

- Java 17 | Spring Boot 3.2
- MySQL | Spring Data JPA
- Hibernate ORM

```bash
mvn spring-boot:run
```
