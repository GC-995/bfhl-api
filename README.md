# BFHL API

Java Spring Boot solution for the Bajaj Finserv Health API round.

## Endpoint

```http
POST /bfhl
Content-Type: application/json
```

Request:

```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

Response:

```json
{
  "is_success": true,
  "user_id": "ruhaan_sharma_09092005",
  "email": "ruhaan2136.be232chitkara.edu.in",
  "roll_number": "2310992136",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

## Run Locally

```bash
mvn spring-boot:run
```

The app starts on `http://localhost:8080` by default.

## Test

```bash
mvn test
```

## Deploy

This project is ready for Render or Railway using Maven or Docker.

Build command:

```bash
mvn clean package
```

Start command:

```bash
java -jar target/bfhl-api-0.0.1-SNAPSHOT.jar
```

For Render, create a new Web Service from this repository and select Docker. After deployment, submit the public URL with `/bfhl` at the end.
