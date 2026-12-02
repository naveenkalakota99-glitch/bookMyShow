# Online Movie Ticket Booking System

A starter REST API backend using Java 8, Spring Boot 2.7, Spring Data JPA and MySQL.

## Requirements
- JDK 8
- Maven 3.6+
- MySQL 8+
- Postman (for API testing)

## Setup
1. Create a MySQL user/password or use your local MySQL credentials.
2. Open `src/main/resources/application.properties` and replace `YOUR_MYSQL_PASSWORD`.
3. From this folder run: `mvn spring-boot:run`
4. API base URL: `http://localhost:8080/api`

Hibernate creates the `movie_booking` database tables automatically (the database itself is created by the JDBC URL).

## APIs

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/movies` | List active movies |
| GET | `/api/movies/search?title=leo` | Search movies |
| POST | `/api/movies` | Add movie |
| PUT | `/api/movies/{id}` | Update movie |
| DELETE | `/api/movies/{id}` | Soft-delete movie |
| POST | `/api/bookings` | Book a seat |
| GET | `/api/bookings/history?customerName=Naveen` | Booking history |
| PUT | `/api/bookings/{id}/cancel` | Cancel booking |

## Sample requests

### Add a movie
POST `/api/movies`
```json
{
  "title": "Leo",
  "language": "Tamil",
  "genre": "Action",
  "ticketPrice": 180.00,
  "active": true
}
```

### Book a ticket
POST `/api/bookings`
```json
{
  "movieId": 1,
  "customerName": "Naveen",
  "showTime": "2027-01-15T18:30:00",
  "seatNumber": "A10"
}
```

The booking amount is taken from the movie price on the server. The database has a unique constraint on show time and seat number as a final duplicate-seat safeguard.

## Important learning notes
This is an educational starter project, not a production ticketing platform. For production, model a separate `Show` entity (the same movie can have multiple theatres/screens/showtimes), scope seats to a show, add database-level concurrency handling and proper error handling, authentication/authorization, payment gateway integration, and automated tests. The sample uses customer name for simple history lookup and does not implement real user accounts or payment processing.
