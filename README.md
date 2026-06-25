# simple-swing

A minimal Java Swing "Hello World" desktop application built with Maven and Java 8.

## Requirements

- Java 8 (JDK)
- Maven 3.x

> **Note:** This project uses `javax.xml.bind.DatatypeConverter`, which was removed in Java 11. It must be compiled and run with Java 8.

## Build

```bash
mvn package
```

This produces `target/simple-swing.jar`.

## Run

```bash
java -jar target/simple-swing.jar
```

Opens a small window displaying "Hello World" with a Close button.

## CI

GitHub Actions builds the project on every push and pull request to `main` using JDK 8 (Temurin) and uploads the resulting JAR as a build artifact.
