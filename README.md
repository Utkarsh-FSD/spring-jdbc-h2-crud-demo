# spring-jdbc-h2-crud-demo

# Spring JDBC & H2 CRUD Demo

A lightweight Java 17 console application demonstrating **Spring JDBC** (`JdbcTemplate` and `RowMapper`) with **Spring Boot** and an in-memory **H2 Database**. Built with Maven for easy import into Eclipse or IntelliJ IDEA.

## Features
- **Complete CRUD Operations:** Insert, fetch all, fetch by ID, update salary, and delete employee records.
- **Zero External Setup:** Uses an in-memory H2 database (`jdbc:h2:mem:demodb`) that initializes automatically via `schema.sql` on startup.
- **Clean Architecture:** Uses `RowMapper` to map SQL `ResultSet` rows to Java POJOs inside a `@Repository` layer.
- **Automated Startup Execution:** Runs a full CRUD walkthrough in the console via `CommandLineRunner`.

## Tech Stack
- **Language:** Java 17
- **Framework:** Spring Boot 3.3.5 (`spring-boot-starter-jdbc`)
- **Database:** H2 (In-Memory)
- **Build Tool:** Maven
- **IDE:** Eclipse IDE

## Project Structure
```text
spring_jdbcday2/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/example/demo/
        │       ├── DemoApplication.java      # Main class & CommandLineRunner CRUD demo
        │       ├── Employee.java             # Model / POJO class
        │       └── EmployeeRepository.java   # JdbcTemplate & RowMapper DAO layer
        └── resources/
            ├── application.properties        # H2 datasource & SQL init config
            └── schema.sql                    # Automatic table creation script
            
## How to Run
1. **Clone the repository:**
   ```bash
git clone [https://github.com/Utkarsh-FSD/spring-jdbc-h2-crud-demo.git](https://github.com/Utkarsh-FSD/spring-jdbc-h2-crud-demo.git)            
