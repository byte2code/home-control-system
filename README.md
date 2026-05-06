# Home Control System

Spring Boot REST API for managing rooms and smart devices in a home automation setup.

## What it does

- Create, view, and delete rooms
- Create, list, update, and delete smart devices
- Change device status between `On` and `Off`
- Expose actuator endpoints for operational visibility

## Main endpoints

- `POST /room/add`
- `GET /room/id/{id}`
- `GET /room/all`
- `DELETE /room/delete/id/{id}`
- `GET /devices/all`
- `GET /devices/id/{id}`
- `POST /devices/add`
- `PUT /devices/changeStatus`
- `DELETE /devices/delete/id/{id}`

## Stack

- Java 17
- Spring Boot 3.1.4
- Spring Data JPA
- MySQL
- Lombok

