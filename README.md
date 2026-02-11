# Online Game Shop - Assignment 4 Upgrade

This repository was upgraded from a console JDBC CRUD app (Assignment 3) to a **Spring Boot REST API CRUD** project with PostgreSQL (Assignment 4 requirements).

## Assignment 4 requirement mapping

1. **Spring Initializr stack**: Maven + PostgreSQL Driver + Lombok + Spring Web + Spring Data JPA (+ Validation).
2. **Database**: configure your PostgreSQL DB in `application.properties` (default: `as4`).
3. **DB connection via properties**: done through Spring datasource settings.
4. **Package structure**:
   - `controller`
   - `model/entity`
   - `model/dto`
   - `repository`
   - `service`
   - `service/serviceImpl`
5. **Required class roles**:
   - `GameController`
   - `Game` (Entity)
   - `GameDto` (DTO)
   - `GameRepository`
   - `GameService`
   - `GameServiceImpl`
6. **Full CRUD**: create, read by id, read all, update, delete.
7. **Entity with 5 attributes including id long auto-increment**:
   - `id` (Long, `@GeneratedValue`)
   - `title`
   - `genre`
   - `price`
   - `developer`
8. **Postman testing endpoints**:
   - `POST /api/games`
   - `GET /api/games`
   - `GET /api/games/{id}`
   - `PUT /api/games/{id}`
   - `DELETE /api/games/{id}`

## Run

```bash
mvn spring-boot:run
```

## Example JSON body

```json
{
  "title": "Elden Ring",
  "genre": "Action RPG",
  "price": 59.99,
  "developer": "FromSoftware"
}
```
