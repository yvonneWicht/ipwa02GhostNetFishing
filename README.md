## Set up the project

---

### Prerequisites

- Java 17
- MySQL-Database (Port 3306)
- No separate Maven installation required - the project contains the Maven wrapper

---

### Before running the project

Create Database:
- CREATE DATABASE ghostnetfishing

### Database access

Standard access data is stored in the application.properties. If your local
MySQL installation uses different credentials, please adjust the values 
`spring.datasource.username` and `spring.datasource.password` in the application.properties.

#### Attention: Database Configuration is set for testing
Hibernate is configured to creat the schema and fill it with test data at startup and drop it at shutdown.
Change the 'spring.jpa.hibernate.ddl-auto' in the application.properties when the application is no longer in testing mode.
---

### Run the application
- mvnw spring-boot:run

The application runs on port 8080 (localhost:8080)

---

### Sample User Login
- Email: `max@mustermann.de`
- Password: `mustermann`
