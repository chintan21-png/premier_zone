📘 Overview

Premier Zone is a backend application built using Spring Boot and PostgreSQL.
It manages and retrieves football player data that has been imported from a CSV file into a PostgreSQL database.
The project exposes RESTful APIs to fetch and manage player information efficiently.

🏗️ Tech Stack

Java (Spring Boot 3)

Spring Data JPA

PostgreSQL

Maven

IntelliJ IDEA

⚙️ Features

Import CSV data (player statistics) into PostgreSQL

Fetch all players or individual player details via REST APIs

Layered architecture with Controller, Service, and Repository

Uses Spring Boot annotations like @RestController, @Autowired, and @Entity

Easy database configuration via application.properties

🗂️ Project Structure
premier-zone/
 ├── src/main/java/com/pl/premier_zone/
 │   ├── Player.java                # Entity class
 │   ├── PlayerRepository.java      # Repository layer
 │   ├── PlayerService.java         # Business logic
 │   ├── PlayerController.java      # REST controller
 │   └── PremierZoneApplication.java# Main Spring Boot class
 │
 ├── src/main/resources/
 │   ├── static/                    # Static assets (optional)
 │   ├── templates/                 # Thymeleaf templates (optional)
 │   └── application.properties     # Database configuration
 │
 ├── pom.xml                        # Maven dependencies
 └── README.md                      # Project documentation

💾 Database Setup

Create Database

CREATE DATABASE chintan;


Import CSV into PostgreSQL

\COPY player FROM 'C:\\Users\\chint\\Downloads\\prem_stats.csv' DELIMITER ',' CSV HEADER;


Configure application.properties

spring.datasource.url=jdbc:postgresql://localhost:5432/chintan
spring.datasource.username=postgres
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.properties.hibernate.format_sql=true

🚀 Run the Application

Clone this repository:

git clone https://github.com/chintan21-png/premier_zone.git


Open in IntelliJ IDEA.

Run:

mvn spring-boot:run


Access the APIs:

http://localhost:8080/api/players

📊 Example Endpoints
Method	Endpoint	Description
GET	/api/players	Get all players
GET	/api/players/{id}	Get player by ID
🧠 Future Improvements

Add filters (by goals, nationality, or position)

Integrate React or Angular frontend

Implement authentication (Spring Security + JWT)

✨ Author

Chintan Nakum
📍 Developed using Spring Boot and PostgreSQL
🔗 https://github.com/chintan21
