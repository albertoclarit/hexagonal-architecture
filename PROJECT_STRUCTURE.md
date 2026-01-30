# Project Structure

This document describes the project structure in a **detailed, requirement-ready** way.

## Root

```
clean_architecture/
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
├── README.md
├── PROJECT_STRUCTURE.md
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/example/enrollment/
    │   │       ├── StudentEnrollmentApplication.java
    │   │       ├── domain/
    │   │       ├── application/
    │   │       ├── adapters/
    │   │       └── config/
    │   └── resources/
    │       └── application.yml
    └── test/
        └── java/
            └── com/example/enrollment/
                └── StudentEnrollmentApplicationTests.java
```

## `src/main/java/com/example/enrollment`

### `StudentEnrollmentApplication.java`

- **Role**: Spring Boot entrypoint.
- **Responsibility**: Bootstraps the application.

## Hexagonal Architecture Summary (Ports & Adapters)

This project applies **Hexagonal Architecture** by separating the system into:

- **Core** (business rules + use cases)
  - `domain/` (business concepts)
  - `application/service/` (use case orchestration)
- **Ports** (interfaces that the core exposes/needs)
  - **Inbound ports** (driving side): `application/port/inbound/*`
  - **Outbound ports** (driven side): `application/port/outbound/*`
- **Adapters** (implementations that connect ports to the outside world)
  - **Driving adapters** (call inbound ports):
    - REST: `adapters/web/controller/*`
    - Kafka consumer: `adapters/kafka/listener/*`
  - **Driven adapters** (implement outbound ports):
    - JPA persistence: `adapters/persistence/adapter/*`
    - Kafka publisher: `adapters/kafka/publisher/*`

### Advantages of this approach

- **Multiple inputs, same use cases**
  - REST and Kafka can both call the same inbound port (e.g., `EnrollmentUseCases.enroll(...)`) without duplicating business logic.
- **Swappable infrastructure**
  - Persistence (JPA/H2) and messaging (Kafka) are behind outbound ports, so they can be replaced with minimal impact on the core.
- **Improved testability**
  - Application services can be unit-tested by mocking outbound ports (no need to start Spring MVC, Kafka, or a database).
- **Clear dependency direction**
  - Adapters depend on ports; the core depends on abstractions, not frameworks, helping keep business logic stable as technology changes.

## Domain Layer (`domain/`)

**Goal**: Hold the business concepts and rules. No Spring / no JPA.

```
 domain/
 ├── model/
 │   ├── Course.java
 │   ├── Enrollment.java
 │   └── Student.java
 └── repository/
     ├── CourseRepository.java
     ├── EnrollmentRepository.java
     └── StudentRepository.java
```

- `domain/model`
  - **Role**: Core business objects (immutable domain records).
- `domain/repository`
  - **Role**: Domain repository contracts (conceptual interfaces). In this codebase, the actual ports used by the application are defined under `application/port/outbound`.

## Application Layer (`application/`)

**Goal**: Implement use cases and define ports (Hexagonal Architecture).

```
 application/
 ├── exception/
 │   ├── ConflictException.java
 │   └── NotFoundException.java
 ├── port/
 │   ├── inbound/
 │   │   ├── CourseUseCases.java
 │   │   ├── EnrollmentUseCases.java
 │   │   └── StudentUseCases.java
 │   └── outbound/
 │       ├── CoursePersistencePort.java
 │       ├── EnrollmentEventPublisher.java
 │       ├── EnrollmentPersistencePort.java
 │       └── StudentPersistencePort.java
 ├── service/
 │   ├── CourseService.java
 │   ├── EnrollmentService.java
 │   └── StudentService.java
 └── usecase/
     ├── course/
     ├── enrollment/
     └── student/
```

### `application/port/inbound`

- **Role**: Inbound ports (driving side). Interfaces describing what the application can do.
- **Used by**:
  - REST controllers (`adapters/web/...`)
  - Kafka listeners (`adapters/kafka/...`)

### `application/port/outbound`

- **Role**: Outbound ports (driven side). Interfaces describing what the application needs from external systems.
- **Implemented by**:
  - JPA persistence adapters (`adapters/persistence/adapter/...`)
  - Kafka publisher adapter (`adapters/kafka/publisher/...`)

### `application/service`

- **Role**: Application services implementing inbound ports.
- **Note**: `EnrollmentService` publishes an outbound Kafka event after a successful enrollment.

### `application/usecase`

- **Role**: Use case classes (kept for sample/demo evolution).
- **Note**: The authoritative “hexagonal” entry points are the inbound ports + services.

## Adapters (`adapters/`)

**Goal**: Infrastructure and frameworks that connect the outside world to the core.

```
 adapters/
 ├── web/
 ├── persistence/
 └── kafka/
```

### Web Adapter (`adapters/web/`) - Driving Adapter

```
 adapters/web/
 ├── controller/
 │   ├── CourseController.java
 │   ├── EnrollmentController.java
 │   └── StudentController.java
 ├── dto/
 │   ├── CourseCreateRequest.java
 │   ├── CourseResponse.java
 │   ├── CourseUpdateRequest.java
 │   ├── EnrollmentResponse.java
 │   ├── StudentCreateRequest.java
 │   ├── StudentResponse.java
 │   └── StudentUpdateRequest.java
 ├── exception/
 │   ├── ApiError.java
 │   └── GlobalExceptionHandler.java
 └── mapper/
     ├── CourseWebMapper.java
     ├── EnrollmentWebMapper.java
     └── StudentWebMapper.java
```

- **Role**: HTTP API layer.
- **Depends on**: inbound ports (`application/port/inbound`).

### Persistence Adapter (`adapters/persistence/`) - Driven Adapter

```
 adapters/persistence/
 ├── adapter/
 │   ├── CourseRepositoryJpaAdapter.java
 │   ├── EnrollmentRepositoryJpaAdapter.java
 │   └── StudentRepositoryJpaAdapter.java
 ├── entity/
 │   ├── CourseEntity.java
 │   ├── EnrollmentEntity.java
 │   └── StudentEntity.java
 ├── mapper/
 │   ├── CourseMapper.java
 │   ├── CourseMapStruct.java
 │   ├── EnrollmentMapper.java
 │   ├── EnrollmentMapStruct.java
 │   ├── StudentMapper.java
 │   └── StudentMapStruct.java
 └── springdata/
     ├── CourseJpaRepository.java
     ├── EnrollmentJpaRepository.java
     └── StudentJpaRepository.java
```

- `entity/`
  - **Role**: JPA entities.
- `springdata/`
  - **Role**: Spring Data JPA repositories.
- `adapter/`
  - **Role**: Outbound adapters implementing persistence ports.
- `mapper/`
  - **Role**: Conversion between domain objects and JPA entities.
  - **Note**:
    - MapStruct mappers are the primary mappers used by the JPA adapters.
    - The legacy manual mappers (`StudentMapper`, `CourseMapper`, `EnrollmentMapper`) still exist in the folder but are no longer used by the persistence adapters.

### Kafka Adapter (`adapters/kafka/`)

```
 adapters/kafka/
 ├── event/
 │   ├── EnrollStudentEvent.java
 │   └── EnrollmentSuccessfulEvent.java
 ├── listener/
 │   └── EnrollmentEventListener.java
 └── publisher/
     └── EnrollmentKafkaPublisher.java
```

- `listener/` (**Driving adapter**)
  - **Role**: Consumes enrollment commands from Kafka and calls inbound ports.
  - **Topic**: `enrollment-commands`
- `publisher/` (**Driven adapter**)
  - **Role**: Publishes enrollment success domain events to Kafka.
  - **Topic**: `enrollment-events`
- `event/`
  - **Role**: Kafka message payload DTOs.

## Configuration (`config/`)

```
 config/
 ├── KafkaConfig.java
 └── UseCaseConfig.java
```

- `UseCaseConfig`
  - **Role**: Composition root for application services and ports.
- `KafkaConfig`
  - **Role**: Kafka consumer + producer configuration.

## Notes / Dependency Rules

- **Domain** has no dependency on Spring/JPA/Kafka.
- **Application** depends only on:
  - Domain
  - Port interfaces
- **Adapters** depend on:
  - Application ports
  - Frameworks (Spring MVC, Spring Data JPA, Spring Kafka)

This enforces Clean Architecture’s **dependency rule**: dependencies point inward.
