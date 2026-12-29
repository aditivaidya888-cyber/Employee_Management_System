# Employee Management System

A Java Swing desktop application for managing employee records. It includes login, employee creation, viewing, updates, and removal, backed by MySQL.

## Requirements

- JDK 25
- MySQL with the database and tables expected by the application

## Run on Windows

This repository intentionally excludes `src/employee/management/system/Conn.java`. Provide your own `employee.management.system.Conn` implementation at that path, configured for your MySQL database, before running `run.bat`.

Then run `run.bat` from the project directory. It compiles the application into `build/` and launches it.
