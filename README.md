# Marvellous Full Stack Portal

A full-stack **Batch Management Portal** built with **Spring Boot**, **MongoDB**, and a lightweight **HTML/JavaScript** frontend. It supports full CRUD operations for managing institute batches (`name` and `fees`) via REST APIs and a browser UI.

## Features

- Create, read, update, and delete batch entries (CRUD)
- RESTful API backed by MongoDB (`BatchDetails` collection)
- Simple web interface served directly from Spring Boot static resources
- Health-check endpoint to verify the server is running

## Tech Stack

- **Backend:** Java 21, Spring Boot 4.2.0 (Spring Web MVC)
- **Database:** MongoDB (Spring Data MongoDB)
- **Utilities:** Lombok
- **Frontend:** HTML, Vanilla JavaScript (`fetch` API)
- **Build Tool:** Maven (includes Maven Wrapper)

## Project Structure

```text
marvellousFullStackPortal/
├── src/main/java/com/marvellous/marvellousFullStackPortal/
│   ├── MarvellousFullStackPortalApplication.java
│   ├── Entity/
│   │   └── BatchEntry.java          # MongoDB document (id, name, fees)
│   ├── Repository/
│   │   └── BatchEntryRepository.java
│   ├── service/
│   │   └── BatchEntryService.java
│   └── controller/
│       ├── BatchEntryController.java # CRUD endpoints (/batches)
│       └── HealthCheck.java          # Health check (/Check)
├── src/main/resources/
│   ├── application.properties
│   └── static/
│       └── index.html                # Web UI
└── pom.xml
```

## Prerequisites

- **Java 21** or higher
- **MongoDB** running locally on `mongodb://localhost:27017`

## Getting Started

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd marvellousFullStackPortal
   ```

2. **Configure MongoDB** (if different from local default)

   Update `src/main/resources/application.properties`:
   ```properties
   spring.application.name=marvellousFullStackPortal
   spring.mongodb.uri=mongodb://localhost:27017/MarvellousFullStackXX
   ```

3. **Run the application**

   - On macOS/Linux:
     ```bash
     ./mvnw spring-boot:run
     ```
   - On Windows:
     ```cmd
     mvnw.cmd spring-boot:run
     ```

4. **Open in browser**
   - Web Portal: `http://localhost:8080/`
   - Health Check: `http://localhost:8080/Check`

## API Endpoints

| Method | Endpoint              | Description            | Status Codes          |
| ------ | --------------------- | ---------------------- | --------------------- |
| GET    | `/Check`              | Check if app is live   | `200 OK`              |
| GET    | `/batches`            | Get all batches        | `200 OK`, `404 Not Found` |
| GET    | `/batches/id/{myid}`  | Get a batch by ID      | `200 OK`, `404 Not Found` |
| POST   | `/batches`            | Create a new batch     | `201 Created`, `400 Bad Request` |
| PUT    | `/batches/id/{myid}`  | Update a batch by ID   | `200 OK`, `404 Not Found` |
| DELETE | `/batches/id/{myid}`  | Delete a batch by ID   | `204 No Content`      |

### Sample Request Body (`POST` / `PUT`)

```json
{
  "name": "PPA",
  "fees": 21000
}
```

## Future Enhancements

- Add input validation and better error messages
- Improve UI styling and display batches in a table
- Add search/filter support and unit tests
- Use environment variables for the MongoDB URI before deploying

## Author

- **Your Name** — Omkar Ingale
