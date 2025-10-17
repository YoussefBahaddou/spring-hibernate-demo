# Spring Hibernate Demo

## Description
This project is a demonstration of integrating the Spring Framework with Hibernate ORM for managing persistent entities in a MySQL database. It uses Maven for dependency management and builds a simple CRUD (Create, Read, Update, Delete) system for a `Product` entity. The project showcases dependency injection, transaction management, and database operations using Spring and Hibernate.

The project includes:
- Maven configuration with necessary dependencies.
- Spring configuration for beans, data source, and transaction management.
- Hibernate setup for entity mapping and session management.
- A generic DAO interface and implementation for CRUD operations.
- Test classes to verify configuration and functionality.

## Project Structure
```
src/
├── main/
│   ├── java/
│   │   ├── com/example/
│   │   │   ├── entities/
│   │   │   │   └── Product.java          # JPA entity class
│   │   │   ├── dao/
│   │   │   │   └── IDao.java             # Generic DAO interface
│   │   │   ├── metier/
│   │   │   │   └── ProductDaoImpl.java   # DAO implementation for Product
│   │   │   ├── util/
│   │   │   │   └── HibernateConfig.java  # Spring configuration class
│   │   │   ├── TestHibernate.java        # Test class for Hibernate config
│   │   │   └── Presentation2.java        # Test class for DAO operations
│   └── resources/
│       └── application.properties        # Database and Hibernate properties
pom.xml                                   # Maven configuration
```

## Dependencies
The project uses the following Maven dependencies (from pom.xml):
- `org.springframework:spring-context:5.3.22` - Core Spring context for dependency injection.
- `org.springframework:spring-orm:5.3.22` - Spring ORM support for Hibernate integration.
- `org.hibernate:hibernate-core:5.6.12.Final` - Hibernate ORM core for entity persistence.
- `mysql:mysql-connector-java:8.0.29` - MySQL JDBC driver.
- `org.springframework:spring-tx:5.3.22` - Spring transaction management.
- `javax.validation:validation-api:2.0.1.Final` - Bean validation API.

## Configuration
### application.properties
```
spring.datasource.url=jdbc:mysql://localhost:3306/testdb?serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

This configures the MySQL database connection, Hibernate dialect, DDL auto-update, and SQL logging.

### HibernateConfig.java
- Defines beans for DataSource, SessionFactory, and TransactionManager.
- Scans packages for entities and components.

## Classes Overview
- **Product.java**: JPA entity with fields id (int), name (String), price (double).
- **IDao.java**: Generic interface for CRUD operations (create, delete, update, findById, findAll).
- **ProductDaoImpl.java**: Implements IDao for Product using Hibernate Session.
- **TestHibernate.java**: Verifies SessionFactory and TransactionManager setup.
- **Presentation2.java**: Tests DAO by creating and saving a Product.

## Results Obtained vs. Expected
### Expected Outcomes
- Maven compilation succeeds without errors.
- Hibernate configuration loads correctly, creating the Product table in MySQL.
- DAO operations (create) work, inserting a Product record into the database.
- Test classes run without exceptions, confirming Spring beans and Hibernate sessions are properly configured.

### Actual Results
- **Maven Compile**: Successful, with warnings about unchecked operations (normal for generics).
- **TestHibernate Execution**: Ran successfully, logged Hibernate version, created Product table via DDL, and confirmed SessionFactory/TransactionManager beans.
- **Presentation2 Execution**: Ran successfully, inserted a Product ("Produit 1", 100.0) into the database, printed confirmation message.
- **Database**: Product table created with auto-increment id, name, and price columns. Record inserted as expected.
- **Issues**: Minor warnings about thread interruption (not critical) and obsolete Java version (source/target 8).

All expected outcomes were met. The project demonstrates successful integration of Spring and Hibernate for basic CRUD operations.

## Database Screenshot

![Screenshot 2025-10-17 202231](https://github.com/user-attachments/assets/8e28f7e4-8fe1-432b-80d7-c2fd4271a88e)


## How to Run
1. Ensure MySQL is running locally with a database named `testdb`.
2. Update `application.properties` with your MySQL credentials if needed.
3. Run `mvn compile` to build.
4. Run `mvn exec:java -Dexec.mainClass=com.example.TestHibernate` to test config.
5. Run `mvn exec:java -Dexec.mainClass=com.example.Presentation2` to test DAO.
6. Check MySQL for the Product table and data.

## Prerequisites
- JDK 8 or higher.
- Maven installed.
- MySQL Server running locally.
