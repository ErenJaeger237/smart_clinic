# Hospital Management System (HMS) - Design Specification

## 1. Understanding Summary
*   **Project Name:** Smart Clinic (HMS)
*   **Goal:** A standalone desktop application to manage patient records, doctor profiles, and appointments.
*   **Target User:** Hospital administrators (Small Clinic environment).
*   **Key Constraints:** Kotlin, Compose for Desktop, SQLite (Room), Offline-first.

## 2. Assumptions & Constraints
*   **Scale:** Optimized for ~5,000 patient records.
*   **Persistence:** Uses SQLite via Room for local data storage.
*   **Uniqueness:** Uses UUIDs for all primary keys to facilitate future cloud synchronization.
*   **Performance:** All critical operations must respond within 2 seconds.

## 3. Decision Log
| Decision | Rationale |
| :--- | :--- |
| **Clean Architecture** | Ensures high maintainability and prepares the system for future cloud/API integration. |
| **UUID Primary Keys** | Avoids ID collisions during future data merging/syncing. |
| **Room Database** | Provides compile-time SQL validation and native Coroutine support. |
| **Unidirectional Data Flow** | Simplifies state management in the Compose UI. |

## 4. Architectural Layers

### Data Layer (Infrastructure)
*   **Room Database:** Local persistence implementation.
*   **Entities:** `PatientEntity`, `DoctorEntity`, `AppointmentEntity`.
*   **Mappers:** Converts between Entities and Domain models.

### Domain Layer (Business Logic)
*   **Models:** `Patient`, `Doctor`, `Appointment`.
*   **Repository Interfaces:** `PatientRepository`, `DoctorRepository`, `AppointmentRepository`.
*   **Use Cases:** 
    *   `RegisterPatientUseCase`
    *   `ScheduleAppointmentUseCase`
    *   `GetDashboardStatsUseCase`

### Presentation Layer (UI)
*   **Framework:** Jetpack Compose for Desktop.
*   **ViewModels:** Manage UI state using `StateFlow`.
*   **Navigation:** Handle screen transitions (Dashboard, Patients, Doctors, Appointments).

## 5. Testing Strategy
*   **Unit Tests:** Business logic in Use Cases and ViewModels (MockK).
*   **Integration Tests:** Room database and Repository implementations (In-memory DB).
*   **UI Tests:** Critical flows using Compose Test Rule.
