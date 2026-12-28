# CitaLocal

**A REST API for managing cleaning services, clients and appointments.**

CitaLocal is a backend project developed with Java and Spring Boot. Its purpose is to provide a REST API for managing the daily operations of a cleaning service company.

The project is being developed as a personal learning and portfolio project, focusing on backend development, REST API design, database persistence and software architecture.

> **Project status:** In development.

## Technologies

- **Java 21**
- **Spring Boot**
- **Spring Data JPA**
- **Hibernate**
- **PostgreSQL**
- **Docker & Docker Compose**
- **Maven**
- **Lombok**
- **Jakarta Bean Validation**

## Features

### Client management

- Create clients.
- Retrieve all clients.
- Retrieve a client by ID.
- Update client information.
- Delete clients.
- Validate incoming data.

### Cleaning service management

- Create cleaning services.
- Retrieve all available cleaning services.
- Retrieve a cleaning service by ID.
- Update cleaning service information.
- Search for cleaning services by price.
- Prevent duplicate service names.

### Appointment management

- Create appointments.
- Associate appointments with existing clients.
- Associate appointments with existing cleaning services.
- Update appointment information.
- Manage appointment statuses.

### Error handling

- Centralized exception handling.
- Validation error responses.
- Appropriate HTTP status codes.
- Handling of invalid JSON requests and missing resources.

## Architecture

The application follows a layered architecture to separate responsibilities and keep the code organized.

```text
Controller
    |
    v
Service
    |
    v
Repository
    |
    v
PostgreSQL
```

- **Controller:** Handles HTTP requests and API responses.
- **Service:** Contains application logic and business rules.
- **Repository:** Manages database operations through Spring Data JPA.
- **Entity:** Represents the database model.
- **DTO:** Defines the data exchanged through the API.

## Data model

The current domain model includes three main entities:

- **Client:** Stores customer information.
- **CleaningService:** Represents the cleaning services offered by the company.
- **Appointment:** Represents a scheduled appointment.

Main relationships:

- One client can have multiple appointments.
- One cleaning service can be associated with multiple appointments.
- Each appointment belongs to one client and one cleaning service.

## Requirements

To run the project locally, you need:

- Java 21
- Docker Desktop
- Git

## Getting started

### 1. Clone the repository

```bash
git clone https://github.com/ivanec96/cleaning_services.git
cd cleaning_services
```

### 2. Configure environment variables

Create a `.env` file in the project root directory.

Use the following example:

```dotenv
POSTGRES_DB=citalocal
POSTGRES_USER=citalocaluser
POSTGRES_PASSWORD=your_password
```

Make sure to use your own password.

### 3. Start PostgreSQL

Run Docker Compose:

```bash
docker compose up -d
```

This starts a PostgreSQL container using the configuration defined in `compose.yaml`.

The database is exposed on port `5433`.

### 4. Configure the database connection

Set the `DB_PASSWORD` environment variable in your IDE or execution environment, using the same password configured in the `.env` file.

The application uses the following database configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5433/citalocal
spring.datasource.username=citalocaluser
spring.datasource.password=${DB_PASSWORD}
```

### 5. Run the application

You can run the application from your IDE or use the Maven Wrapper.

On Windows:

```bash
mvnw.cmd spring-boot:run
```

On Linux or macOS:

```bash
./mvnw spring-boot:run
```

The API will be available at:

```text
http://localhost:8080
```

## API Endpoints

### Clients

| Method | Endpoint        | Description             |
| ------ | --------------- | ----------------------- |
| POST   | `/clients`      | Create a client         |
| GET    | `/clients`      | Retrieve all clients    |
| GET    | `/clients/{id}` | Retrieve a client by ID |
| PUT    | `/clients/{id}` | Update a client         |
| DELETE | `/clients/{id}` | Delete a client         |

### Cleaning Services

| Method | Endpoint                                   | Description                           |
| ------ | ------------------------------------------ | ------------------------------------- |
| POST   | `/cleaning-service`                        | Create a cleaning service             |
| GET    | `/cleaning-service`                        | Retrieve all cleaning services        |
| GET    | `/cleaning-service/{id}`                   | Retrieve a cleaning service by ID     |
| PUT    | `/cleaning-service/{id}`                   | Update a cleaning service             |
| GET    | `/cleaning-service/price/greater?price=50` | Find services above a specified price |

Appointment endpoints will be documented as the API development progresses.


## Purpose

CitaLocal is a learning project focused on applying backend development concepts through a practical Spring Boot application.

The main goal is to improve knowledge of Java, Spring Boot, REST APIs, relational databases, persistence, validation, exception handling and software architecture.
