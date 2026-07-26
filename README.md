# Football Tournament Management System

A web application developed with **Spring Boot** for managing football tournaments.

## Features

- Tournament management (CRUD)
- Team management (CRUD)
- Player management (CRUD)
- Match management (CRUD)
- Referee management (CRUD)
- Automatic standings calculation
- Pagination
- Advanced player search (React)
- Spring Security authentication
- Exception handling
- PostgreSQL database

## Technologies

- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- PostgreSQL
- Thymeleaf
- React
- Maven

## Getting Started

### Clone the repository

```bash
git clone https://github.com/KindredsMark/football-tournament.git
```

### Configure the database

Create a PostgreSQL database and update the credentials inside:

```
src/main/resources/application.properties
```

### Run the application

```bash
./mvnw spring-boot:run
```

or on Windows

```bash
mvnw.cmd spring-boot:run
```

The application will be available at:

```
http://localhost:8080
```

## Project Structure

```
src/
 ├── controller
 ├── service
 ├── repository
 ├── model
 ├── dto
 ├── config
 └── templates
```

## Author

**Mark (KindredsMark)**

GitHub:
https://github.com/KindredsMark
