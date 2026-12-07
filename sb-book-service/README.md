# sb-book-service

A tiny Spring Boot microservice: give it a book title, get back the author and a short summary.
Data lives in a disk-based SQLite file seeded with 50 well-known books.

## Run

```sh
mvn spring-boot:run
```

The first start creates `./books.db` (set `BOOKS_DB_PATH` to put it elsewhere) and seeds it from
`src/main/resources/data.sql`. Seeding uses `INSERT OR IGNORE`, so restarts don't duplicate rows.

## API

```sh
curl "http://localhost:8080/api/books?name=Dune"
```

```json
{"title":"Dune","author":"Frank Herbert","summary":"Young Paul Atreides is drawn into politics, prophecy and war on the desert planet Arrakis, sole source of the spice."}
```

- Title matching is case-insensitive and ignores surrounding spaces.
- `404` if the book isn't in the database, `400` if `name` is blank.
