# Practical3
Java desktop app for managing an animal adoption centre: add and track animals, record adopters, and process adoptions. Data is stored in an SQLite database via JDBC.

Built as a project for CS1003 at University of St Andrews, Spring 2026

## Features
- Add, edit, view, and remove animals (name, species, breed, age, status)
- Register adopters and their contact details
- Process adoptions and mark animals as adopted
- Search/filter animals by species or availability
- Data persists between sessions using SQLite

## Tech Stack
- **Java** 
- **SQLite** for the database
- **JDBC** (sqlite-jdbc driver) to run SQL queries from Java
- [Swing / JavaFX / console interface, whichever you used]

## Database Design
| Table      | Purpose                                  |
|------------|------------------------------------------|
| `animals`  | Each animal and its adoption status       |
| `adopters` | People who have adopted or applied        |
| `adoptions`| Links an adopter to an animal, with date  |

## How to Run
1. Clone the repo:
   `git clone https://github.com/YOUR-USERNAME/animal-adoption-centre.git`
2. Open it in VSCode
3. Make sure the sqlite-jdbc `.jar` is on the classpath (or run with Maven/Gradle).
4. Run `Main.java`. The database file is created automatically on first run.

## Screenshots

## What I Learned
- Designing a relational database with primary and foreign keys
- Writing SQL (CREATE, INSERT, SELECT, UPDATE, DELETE) and running it from Java with JDBC
- Using PreparedStatements to avoid SQL injection
- Structuring a Java project into classes for models and database access
- - 
