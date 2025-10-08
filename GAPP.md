# GEMINI Project Context: APPLE

## Project Overview

This is a Java Spring Boot web application designed as a tool for migrating XML data within a Microsoft SQL Server database. The primary purpose is to read records from an `Entradas` table, parse a `Contenido_XML` field, and transform its structure from an old format to a new one.

The migration specifically looks for XML nodes related to addresses (`Provincia`, `Distrito`, `Corregimiento`, `Poblado`) and consolidates them into a new, unified `<direccion>` XML element.

The application provides a simple web interface built with Thymeleaf that allows a user to:
- View statistics about the migration status.
- Trigger the migration for a single record by its ID.
- Trigger the migration for all pending records.
- View the migrated data in a table.

**Key Technologies:**
- **Backend:** Java 17, Spring Boot
- **Data Access:** Spring Data JPA, Hibernate
- **Database:** Microsoft SQL Server
- **Frontend:** Thymeleaf
- **Build:** Apache Maven

## Building and Running

This is a standard Maven project. The Maven wrapper (`mvnw`) is included.

### Building the project

To build the project and create the JAR file, run:
```bash
./mvnw clean install
```
On Windows, use `mvnw.cmd clean install`.

### Running the application

You can run the application in two ways:

1.  **Using the JAR file:**
    ```bash
    java -jar target/Apps-0.0.1-SNAPSHOT.jar
    ```

2.  **Using the Spring Boot Maven plugin:**
    ```bash
    ./mvnw spring-boot:run
    ```

The application will start on port `8080` by default. You can access the web interface at [http://localhost:8080/migracion](http://localhost:8080/migracion).

### Running tests

To run the tests, execute:
```bash
./mvnw test
```

## Development Conventions

- **Architecture:** The project follows a standard Model-View-Controller (MVC) architecture, with clear separation into `controller`, `Service`, `Repository`, and `Model` packages.
- **Data Access:** The `EntradaRepository` uses Spring Data JPA for standard CRUD operations and includes custom, performance-oriented native SQL queries for specific migration-related lookups.
- **Migration Logic:** The core XML transformation logic is encapsulated within the `EntradaMigrationServiceImpl`. This service is transactional.
- **Configuration:** Database connection details and server properties are configured in `src/main/resources/application.properties`.
- **Frontend:** The user interface is a single `home.html` page rendered by the `HomeController` using Thymeleaf.
