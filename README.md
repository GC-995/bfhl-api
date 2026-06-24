# BFHL API

Ruhaan Sharma, 2310992136, solution for the Bajaj Finserv Health Limited API round.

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
  "email": "ruhaan2136.be23@chitkara.edu.in",
  "roll_number": "2310992136",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

