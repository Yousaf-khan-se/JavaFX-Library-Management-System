# JavaFX Library Management System

## Description
A desktop-based GUI application built using JavaFX and JDBC to manage a library's book inventory. This project implements the Model-View-Controller (MVC) design pattern and connects to a SQL Server database to perform full CRUD (Create, Read, Update, Delete) operations.

## Concepts Demonstrated
* **JavaFX GUI Design:** Usage of FXML, Controllers, TableViews, and Menus.
* **MVC Architecture:** Clean separation between the database layer, the UI logic, and the Data Models.
* **JDBC Integration:** Connecting Java to a Microsoft SQL Server database.
* **UML Modeling:** Includes a StarUML (`.mdj`) domain and class diagram modeling the system design.

## Features
* **Add/Edit/Delete Books:** Form dialogs to manage the library inventory.
* **View & Search:** Filter books by ID, Title, or Author.
* **Sorting:** Clickable TableColumn sorting for ID, Title, Author, and ISBN.
* **Status Tracking:** Visual feedback provided via a status bar for database actions.

## Setup & Configuration
1. **Database:** Ensure Microsoft SQL Server is running. Create a database named `Sessional` and a table named `books` (columns: `id`, `title`, `author`, `isbn`, `availability`).
2. **Connection String:** In `DatabaseController.java`, update the JDBC URL to match your local SQL server instance name/credentials.
3. **Libraries:** Ensure the JavaFX SDK and the MS SQL Server JDBC Driver (`mssql-jdbc`) are added to your project build path.

## How to Run
Run `MainApplication.java` through your IDE (Eclipse/IntelliJ) with the appropriate JavaFX VM arguments (e.g., `--module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml`).
