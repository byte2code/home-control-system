# Home Control System

Spring Boot REST API for managing smart home rooms and devices with MySQL persistence and status validation.

## Overview

This project demonstrates a compact home-automation management API. It supports adding, listing, fetching, and deleting rooms, along with adding, updating, listing, and deleting smart devices. Device status is constrained to `On` and `Off`, keeping the API focused on a simple but practical control workflow.

## Concepts and Features Covered

- Spring Boot REST API setup
- Spring Data JPA repository pattern
- MySQL-backed persistence
- CRUD operations for rooms
- CRUD operations for smart devices
- Device status validation
- Custom exception handling for invalid statuses
- Actuator exposure for application monitoring

## Tech Stack

- Java 17
- Spring Boot 3.1
- Spring Web
- Spring Data JPA
- Spring Boot Actuator
- MySQL
- Maven
- Lombok

## Project Structure

```text
homeControl I template/
├── README.md
├── CHANGELOG.md
├── pom.xml
├── mvnw
├── mvnw.cmd
└── src/
    └── main/
        ├── java/com/cn/homeControlSystem/
        │   ├── controller/
        │   ├── dto/
        │   ├── excpetion/
        │   ├── model/
        │   ├── repositories/
        │   ├── service/
        │   └── HomeControlSystemApplication.java
        └── resources/
            └── application.yml
```

## How to Run

1. Open a terminal in the project root.
2. Update MySQL settings in `src/main/resources/application.yml` if needed.
3. Run `mvn test`.
4. Run `mvn spring-boot:run`.

Available endpoints:

- `POST /room/add`
- `GET /room/id/{id}`
- `GET /room/all`
- `DELETE /room/delete/id/{id}`
- `GET /devices/all`
- `GET /devices/id/{id}`
- `POST /devices/add`
- `PUT /devices/changeStatus`
- `DELETE /devices/delete/id/{id}`

Access notes:

- Device status must be `On` or `Off`.
- `/actuator/**` endpoints are enabled through the application configuration.

Example room body:

```json
{
  "name": "Living Room"
}
```

Example device body:

```json
{
  "name": "Air Conditioner",
  "type": "Appliance",
  "status": "On",
  "roomId": 1
}
```

## GitHub Metadata

- Suggested repository description: `Spring Boot home control API for rooms, smart devices, and status-validated device management.`
- Suggested topics: `java`, `java-17`, `spring-boot`, `spring-data-jpa`, `mysql`, `rest-api`, `home-automation`, `smart-home`, `actuator`, `maven`, `lombok`, `portfolio-project`
