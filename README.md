# FlightBookingApplication
# Flight Booking Application

A simple flight search and booking application built using Java and Spring Boot. The project demonstrates a layered backend architecture, Spring Dependency Injection, MVC request handling, and JSP-based view rendering.

## Overview

The application allows users to search for available flights using their source and destination locations.

Flight information is currently maintained in an in-memory Java collection. Users can search by providing both source and destination or by providing only the source.

## Tech Stack

- **Language:** Java 25
- **Framework:** Spring Boot 4.2.0
- **Backend:** Spring MVC
- **View Technology:** JSP
- **Dependency Injection:** Spring IoC Container
- **Boilerplate Reduction:** Lombok
- **Build Tool:** Maven
- **Server:** Embedded Tomcat

## Project Structure

```text
FlightBookingApplication/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/mickey/FlightBookingApplication/
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── FlightController.java
│   │   │       │
│   │   │       ├── database/
│   │   │       │   ├── FlightList.java
│   │   │       │   └── SimpleFlightList.java
│   │   │       │
│   │   │       ├── entity/
│   │   │       │   └── Flight.java
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   └── FlightRepository.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   └── FlightService.java
│   │   │       │
│   │   │       └── FlightBookingApplication.java
│   │   │
│   │   ├── resources/
│   │   │   └── application.yaml
│   │   │
│   │   └── webapp/
│   │       └── WEB-INF/
│   │           └── views/
│   │               ├── search.jsp
│   │               └── success.jsp
│   │
│   └── test/
│
├── .mvn/
├── mvnw
├── mvnw.cmd
└── pom.xml
```

## Application Architecture

The application follows a layered architecture:

**1. Controller Layer**
- Handles incoming HTTP requests.
- Accepts source and destination parameters.
- Passes search requests to the service layer.
- Adds search results to the Model.
- Returns the appropriate JSP view.

**2. Service Layer**
- Contains flight search business logic.
- Filters flights based on source and destination.
- Supports searching using source alone.

**3. Repository Layer**
- Acts as an intermediary between the service and data source.
- Retrieves flight information through the FlightList interface.

**4. Database Layer**
- Defines the FlightList interface.
- Provides SimpleFlightList as its implementation.
- Stores sample flight records in an in-memory ArrayList.

**5. Entity Layer**
- Contains the Flight model.
- Defines flight number, source, and destination.

## Implemented Features

- Flight search using source and destination.
- Search using source only.
- Case-insensitive source and destination matching.
- In-memory flight data storage.
- Layered application architecture.
- Constructor-based dependency injection using Lombok.
- Spring-managed components and services.
- JSP-based search and results pages.
- MVC Model attribute handling.

## Flight Search Workflow

```text
       User
        |
        v
    search.jsp
        |
        | POST /flightsearchresult
        v
 FlightController
        |
        v
   FlightService
        |
        v
 FlightRepository
        |
        v
    FlightList
        |
        v
  SimpleFlightList
        |
        v
  Filter Flight Data
        |
        v
 FlightController
        |
        | Add results to Model
        v
    success.jsp
        |
        v
   Display Results
```

## Sample Flight Data

The application currently contains the following sample records:

| Flight Number | Source | Destination |
|---|---|---|
| A1220 | LA | BERLIN |
| A1222 | LA | DELHI |
| A1225 | PARIS | BENGALURU |
| A1226 | PARIS | BERLIN |
| A1223 | KOLKATA | DELHI |
| A1228 | MUMBAI | GOA |
| A1229 | PUNE | MUMBAI |

## Running the Application

### Prerequisites

- JDK 25
- IntelliJ IDEA or another Java IDE
- Maven Wrapper (included in the project)

### Run using IntelliJ IDEA

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Configure JDK 25.
4. Allow Maven to resolve dependencies.
5. Run `FlightBookingApplication.java`.

### Run using Windows PowerShell

```powershell
# Clone the repository
git clone <YOUR_REPOSITORY_URL>

# Navigate into the project
cd FlightBookingApplication

# Clean and build
.\mvnw clean package

# Run the application
.\mvnw spring-boot:run
```

## Testing the Application

Open the application in your browser:

```text
http://localhost:8080/
```

Use the search form to provide the source and destination.

Example:

```text
Source: LA
Destination: BERLIN
```

Expected result:

```text
Flight Number: A1220
Source: LA
Destination: BERLIN
```

You can also leave the destination empty to retrieve all flights matching the source.

## Concepts Practiced

This project provides practical experience with:

- Spring Boot application structure.
- Spring IoC Container and Bean Management.
- Dependency Injection.
- `@Component`, `@Service`, and `@Repository`.
- Constructor injection using `@RequiredArgsConstructor`.
- Spring MVC request mapping.
- HTTP GET and POST request handling.
- `@RequestParam` and optional request parameters.
- Model attribute handling.
- Java Collections and Stream API.
- Interface-based abstraction.
- JSP view rendering.

## Current Limitations

- Flight records are stored in memory.
- Data is not persisted between application restarts.
- No actual ticket booking or payment functionality is implemented.
- No authentication or authorization is implemented.

## Future Improvements

- Integrate PostgreSQL for persistent flight storage.
- Implement flight booking functionality.
- Add input validation and exception handling.
- Introduce automated unit and integration tests.
- Add booking confirmation functionality.

---

**Project:** FlightBookingApplication  
**Status:** Basic flight search implementation completed.

