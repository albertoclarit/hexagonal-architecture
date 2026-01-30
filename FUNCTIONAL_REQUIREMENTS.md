# Functional Requirements

This document describes the **functional requirements** supported by the Student Enrollment System sample project.

## 1. Student Management

### FR-1 Create Student

- **Description**: The system shall allow a client to create a new student.
- **Input**:
  - Student details (e.g., first name, last name, email)
- **Output**:
  - Created student representation including an identifier.
- **Rules**:
  - Student email must be unique (case-insensitive).

### FR-2 Update Student

- **Description**: The system shall allow a client to update an existing student.
- **Input**:
  - Student identifier
  - Fields to update
- **Output**:
  - Updated student representation.
- **Rules**:
  - Student must exist.

### FR-3 Get Student by ID

- **Description**: The system shall allow a client to retrieve a student by identifier.
- **Input**:
  - Student identifier
- **Output**:
  - Student representation.
- **Rules**:
  - Student must exist.

### FR-4 List Students

- **Description**: The system shall allow a client to list all students.
- **Output**:
  - List of student representations.

### FR-5 Delete Student

- **Description**: The system shall allow a client to delete a student by identifier.
- **Input**:
  - Student identifier
- **Rules**:
  - If the student does not exist, the system shall respond as not found.

## 2. Course Management

### FR-6 Create Course

- **Description**: The system shall allow a client to create a new course.
- **Input**:
  - Course details (e.g., course code, title)
- **Output**:
  - Created course representation including an identifier.
- **Rules**:
  - Course code must be unique (case-insensitive).

### FR-7 Update Course

- **Description**: The system shall allow a client to update an existing course.
- **Input**:
  - Course identifier
  - Fields to update
- **Output**:
  - Updated course representation.
- **Rules**:
  - Course must exist.

### FR-8 Get Course by ID

- **Description**: The system shall allow a client to retrieve a course by identifier.
- **Input**:
  - Course identifier
- **Output**:
  - Course representation.
- **Rules**:
  - Course must exist.

### FR-9 List Courses

- **Description**: The system shall allow a client to list all courses.
- **Output**:
  - List of course representations.

### FR-10 Delete Course

- **Description**: The system shall allow a client to delete a course by identifier.
- **Input**:
  - Course identifier
- **Rules**:
  - If the course does not exist, the system shall respond as not found.

## 3. Enrollment Management

### FR-11 Enroll Student into Course (via REST)

- **Description**: The system shall allow a client to enroll a student into a course through a REST API request.
- **Input**:
  - Student identifier
  - Course identifier
- **Output**:
  - Enrollment representation (enrollment id, student id, course id, enrolled-at timestamp)
- **Rules**:
  - Student must exist.
  - Course must exist.
  - Duplicate enrollment (same student in the same course) is not allowed.

### FR-12 View Students in a Course

- **Description**: The system shall allow a client to retrieve all students enrolled in a given course.
- **Input**:
  - Course identifier
- **Output**:
  - List of students enrolled in the course.
- **Rules**:
  - Course must exist.

## 4. Event-Driven Enrollment (Kafka)

### FR-13 Process Enrollment Commands from Kafka (Driving Adapter)

- **Description**: The system shall be able to accept enrollment commands via Kafka events.
- **Trigger**:
  - A message is published to the `enrollment-commands` topic.
- **Input payload**:
  - `student_id` (UUID)
  - `course_id` (UUID)
- **Behavior**:
  - The system shall invoke the same enrollment use case used by the REST API.
- **Rules**:
  - Student must exist.
  - Course must exist.
  - Duplicate enrollment is not allowed.

### FR-14 Publish Enrollment Successful Domain Event to Kafka (Driven Adapter)

- **Description**: When an enrollment is successfully created, the system shall publish a domain event to Kafka.
- **Trigger**:
  - Successful completion of the enrollment use case.
- **Output destination**:
  - Kafka topic: `enrollment-events`
- **Output payload**:
  - `enrollment_id` (UUID)
  - `student_id` (UUID)
  - `course_id` (UUID)
  - `enrolled_at` (Instant)

## 5. Error Handling Behavior

### FR-15 Not Found Behavior

- **Description**: When a requested Student/Course does not exist, the system shall return a not-found response.

### FR-16 Conflict Behavior

- **Description**: When a request violates a uniqueness rule (e.g., duplicate email, duplicate course code, duplicate enrollment), the system shall return a conflict response.

## 6. Persistence Requirements

### FR-17 Persist Students, Courses, and Enrollments

- **Description**: The system shall persist Students, Courses, and Enrollments.
- **Implementation**:
  - H2 in-memory database.
  - Spring Data JPA.

## 7. Mapping Requirements

### FR-18 Domain <-> Persistence Mapping

- **Description**: The system shall map between domain objects and persistence entities.
- **Implementation**:
  - MapStruct-based mappers used by persistence adapters.

## 8. Out of Scope

- The system does not implement authentication/authorization.
- The system does not implement outbound integration events beyond enrollment success.
- The system does not implement reporting/analytics features.
