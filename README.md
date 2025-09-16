
# Healthflow: A Comprehensive Hospital Management System

**Healthflow** is a full-stack, secure, and user-friendly web application designed to streamline hospital operations. It provides a robust platform for managing patient records, doctor appointments, and administrative tasks, ensuring efficient and organized healthcare services.

## Table of Contents

  - [Features]
  - [Technology Stack]
  - [Prerequisites]
  - [Getting Started]
  - [API Endpoints]
  - [Project Structure]
  - [License]

-----

### Features

  - **Secure Authentication:** Role-based authentication and authorization for Patients, Doctors, and Administrators using Spring Security.
  - **Patient Portal:** Patients can register, book appointments, and view their personal profile and insurance information.
  - **Doctor Portal:** Doctors can log in to view their scheduled appointments and patient details.
  - **Admin Dashboard:** Administrators have full control over the system, with the ability to manage all users, patients, and doctors.
  - **RESTful API:** A clean and well-documented REST API for seamless communication between the frontend and backend.
  - **Data Validation & Error Handling:** Robust backend validation and centralized exception handling for a stable and predictable system.

-----

### Technology Stack

**Backend:**

  - **Java 21**
  - **Spring Boot 3:** Framework for building the backend.
  - **Spring Data JPA & Hibernate:** ORM for database interactions.
  - **Spring Security:** For authentication and authorization.
  - **MySQL:** Relational database for data storage.
  - **Maven:** Dependency management.

**Frontend:**

  - **HTML5:** For content and structure.
  - **CSS3:** For modern, attractive styling.
  - **JavaScript (Vanilla):** For all dynamic behavior and API calls.

-----

### Prerequisites

  - **Java JDK 21**
  - **Maven**
  - **MySQL Server**
  - **Node.js & npm** (Optional, for running a local server)

-----

### Getting Started

#### 1\. Backend Setup

1.  **Clone the repository:**

    ```bash
    git clone https://github.com/Piyush/HealthFlow.git
    cd HospitalManagement
    ```

2.  **Configure the database:**

      - Open `src/main/resources/application.properties`.
      - Update the database URL, username, and password to match your MySQL setup.

    <!-- end list -->

    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/healthflow_db
    spring.datasource.username=root
    spring.datasource.password=your_password
    ```

3.  **Run the application:**

    ```bash
    mvn spring-boot:run
    ```

    The backend will start on `http://localhost:8084`.

#### 2\. Frontend Setup

1.  **Navigate to the frontend directory:**

    ```bash
    cd ../Hospital_management_Frontend
    ```

2.  **Open in a browser:**

      - Simply open the `html/index.html` file in your web browser. You can use an extension like "Live Server" in VS Code for a better development experience.
      - Ensure your backend is running, as the frontend will attempt to connect to `http://localhost:8084`.

-----

### API Endpoints

The API is fully documented through the code and can be tested with a tool like Postman.

| Method | Endpoint                    | Description                                       |
| :----- | :-------------------------- | :------------------------------------------------ |
| `POST` | `/api/auth/register`        | Registers a new Patient or Doctor.                |
| `POST` | `/api/auth/login`           | Authenticates a user and starts a session.        |
| `GET`  | `/api/patients/me`          | Retrieves the profile of the logged-in Patient.   |
| `GET`  | `/api/doctors/me`           | Retrieves the profile of the logged-in Doctor.    |
| `GET`  | `/api/doctors`              | Retrieves a list of all doctors (public access).  |
| `POST` | `/api/appointments`         | Books a new appointment for the logged-in Patient. |
| `GET`  | `/api/admin/users`          | Retrieves a list of all users (Admin only).       |
| `POST` | `/api/insurance/me`         | Manages the logged-in Patient's insurance.        |

-----

### Project Structure

**Backend:**

```
.
├── src/main/java/com/healthflow/...
│   ├── config/              # Spring Security configuration
│   ├── controller/          # REST API endpoints
│   ├── dto/                 # Data Transfer Objects
│   ├── entity/              # JPA entities (models)
│   ├── exception/           # Custom exception handling
│   ├── repository/          # Data access layer
│   └── service/             # Business logic
└── pom.xml
```

**Frontend:**

```
.
├── html/                    # All HTML pages
├── css/                     # All stylesheets
└── js/                      # All JavaScript logic
```

-----
