# Student Enrollment System API (Spring Boot)

A sample **Student Enrollment System** REST API built with **Spring Boot + Gradle** demonstrating **DDD**, **Clean Architecture**, and **Hexagonal (Ports & Adapters)**.

## Features

- CRUD Students
- CRUD Courses
- Enroll Student to a Course
- View Students in a Course

## Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 (in-memory)
- Bean Validation

## Running

- Run tests:

```bash
./gradlew test
```

- Run the server:

```bash
./gradlew bootRun
```

Server runs on `http://localhost:8080`.

H2 Console:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:enrollmentdb`

## API Endpoints

### Students

- `POST /students`
- `GET /students`
- `GET /students/{studentId}`
- `PUT /students/{studentId}`
- `DELETE /students/{studentId}`

### Courses

- `POST /courses`
- `GET /courses`
- `GET /courses/{courseId}`
- `PUT /courses/{courseId}`
- `DELETE /courses/{courseId}`
- `GET /courses/{courseId}/students` (view students in a course)

### Enrollment

- `POST /enrollments/students/{studentId}/courses/{courseId}`

## How this project uses Clean Architecture

Clean Architecture is applied by separating concerns into **domain**, **application**, and **infrastructure/adapters**, while enforcing the **dependency rule**:

- Dependencies always point **inward**.
- The **domain** contains business concepts and rules and is independent of frameworks.
- The **application** coordinates use cases.
- Framework details (HTTP, DB) live at the edges.

### Layers in this repository

- **Domain (Enterprise Business Rules)**
  - `src/main/java/com/example/enrollment/domain/model`
    - `Student`, `Course`, `Enrollment`
  - `src/main/java/com/example/enrollment/domain/repository`
    - domain repository contracts used by the core

- **Application (Use Cases)**
  - `src/main/java/com/example/enrollment/application/service`
    - `StudentService`, `CourseService`, `EnrollmentService`
    - Contains the orchestration and rules like:
      - unique student email
      - unique course code
      - no duplicate enrollment
  - `src/main/java/com/example/enrollment/application/exception`
    - `NotFoundException`, `ConflictException`

- **Adapters / Infrastructure (Frameworks & Drivers)**
  - Web (REST)
    - `src/main/java/com/example/enrollment/adapters/web/controller`
      - `StudentController`, `CourseController`, `EnrollmentController`
    - `src/main/java/com/example/enrollment/adapters/web/dto`
    - `src/main/java/com/example/enrollment/adapters/web/exception`
      - `GlobalExceptionHandler`
  - Persistence (JPA)
    - `src/main/java/com/example/enrollment/adapters/persistence/entity`
    - `src/main/java/com/example/enrollment/adapters/persistence/springdata`
    - `src/main/java/com/example/enrollment/adapters/persistence/adapter`

- **Composition Root (Wiring)**
  - `src/main/java/com/example/enrollment/config/UseCaseConfig`
    - Wires inbound ports to application services and outbound ports to adapters.

### Why this is efficient

- Business rules are easy to test and evolve because they are not tied to Spring MVC or JPA.
- Swapping infrastructure is localized:
  - Replace REST controllers with messaging/CLI without touching the core.
  - Replace JPA with another store without changing domain/application logic.

## How this project uses Hexagonal Architecture

Hexagonal Architecture describes the system as:

- **Core** (domain + application use cases)
- **Ports** (interfaces the core exposes/needs)
- **Adapters** (implementations that connect ports to the outside world)

### Ports in this repository

Ports are explicitly modeled under:

- `src/main/java/com/example/enrollment/application/port/inbound`
  - **Inbound ports** (driving side): interfaces that describe what the application can do.
  - `StudentUseCases`, `CourseUseCases`, `EnrollmentUseCases`

- `src/main/java/com/example/enrollment/application/port/outbound`
  - **Outbound ports** (driven side): interfaces the core needs from external systems.
  - `StudentPersistencePort`, `CoursePersistencePort`, `EnrollmentPersistencePort`

### Adapters in this repository

- **Driving adapters** (call inbound ports):
  - REST controllers in `adapters/web/controller`
  - Kafka event listener in `adapters/kafka/listener` (consumes enrollment commands from Kafka)

- **Driven adapters** (implement outbound ports):
  - JPA adapters in `adapters/persistence/adapter`

### Why this is efficient

- Controllers depend on **inbound ports**, not concrete services.
- Kafka listeners depend on **inbound ports**, not concrete services.
- Services depend on **outbound ports**, not on Spring Data repositories.
- Infrastructure can be swapped with minimal ripple effects.
- **Multiple driving adapters** can call the same inbound ports (REST + Kafka + CLI, etc.) without changing the core.

## Kafka Integration (Event-Driven Architecture)

This project demonstrates **event-driven architecture** with both **inbound** and **outbound** Kafka integration.

### Inbound: Enrollment Commands (Driving Adapter)

- **Topic**: `enrollment-commands`
- **Consumer Group**: `enrollment-service`
- **Event Structure**:
  ```json
  {
    "student_id": "uuid",
    "course_id": "uuid"
  }
  ```

**How it works:**
- `EnrollmentEventListener` in `adapters/kafka/listener` listens to the `enrollment-commands` topic.
- When an event arrives, it calls `EnrollmentUseCases.enroll()` (the same inbound port used by REST).
- The same business logic, validation, and error handling apply.

### Outbound: Enrollment Success Events (Driven Adapter)

- **Topic**: `enrollment-events`
- **Event Structure**:
  ```json
  {
    "enrollment_id": "uuid",
    "student_id": "uuid",
    "course_id": "uuid",
    "enrolled_at": "2026-01-30T09:00:00Z"
  }
  ```

**How it works:**
- After a successful enrollment, `EnrollmentService` publishes an `EnrollmentSuccessfulEvent` to Kafka.
- `EnrollmentKafkaPublisher` in `adapters/kafka/publisher` implements the `EnrollmentEventPublisher` outbound port.
- Other services can subscribe to `enrollment-events` to react to enrollment completions (e.g., send notifications, update analytics).

### Hexagonal Pattern: Outbound Ports

- **Outbound Port**: `application/port/outbound/EnrollmentEventPublisher`
- **Driven Adapter**: `adapters/kafka/publisher/EnrollmentKafkaPublisher`

The application core depends on the `EnrollmentEventPublisher` interface; the Kafka adapter implements it. This allows swapping Kafka for another event bus (RabbitMQ, SNS, etc.) without changing the core logic.

### Running with Kafka

1. Start a Kafka broker on `localhost:9092`.
2. Create topics:
   - `enrollment-commands` (for inbound commands)
   - `enrollment-events` (for outbound success events)
3. Send enrollment commands to `enrollment-commands`.
4. The listener processes them and publishes success events to `enrollment-events`.

### Configuration

Kafka settings in `application.yml`:

```yaml
spring:
  kafka:
    bootstrap-servers: localhost:9092
    consumer:
      group-id: enrollment-service
      auto-offset-reset: earliest
```

## Adding a new feature (recommended workflow)

- Add/extend domain rules in `domain/model`
- Add a method to an inbound port in `application/port/inbound`
- Implement it in an application service in `application/service`
- If persistence/external I/O is needed:
  - add/extend an outbound port in `application/port/outbound`
  - implement it in an adapter under `adapters/...`
- Expose it via a web endpoint by updating/adding a controller + DTOs

## Notes

- The `application` and `domain` packages are kept free of Spring annotations.
- Spring is used at the edges (controllers, persistence adapters, configuration).
