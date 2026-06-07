# AGENTS.md — How to be productive in this repository

This repository is a minimal Java sample project. The guidance below helps AI coding agents become productive quickly when making changes, adding Spring Boot code, or running/debugging locally.

Key facts
- Project uses a simple Maven layout (will be added under `pom.xml`). Java source lives under `src/main/java`.
- Current seed contains a sample `Main.java` (not packaged). New Spring Boot entry point is `src/main/java/com/example/demo/SampleApplication.java`.

What to edit and where
- Application entrypoint: `src/main/java/com/example/demo/SampleApplication.java` (annotated `@SpringBootApplication`).
- REST controllers: place under `src/main/java/com/example/demo/controller/*`. Example added: `GreetingController.java` exposing `GET /api/greeting`.
- Configuration: `src/main/resources/application.properties` (keeps simple defaults).

Build & run
- This project uses Maven. Build and run locally with:

  mvn -q clean package
  mvn -q spring-boot:run

- To run the fat jar after package:

  java -jar target/sample-0.0.1-SNAPSHOT.jar

Testing & quick checks
- There are no tests in the seed project. Use `mvn -q test` after adding tests.

Project conventions & patterns
- Package root: `com.example.demo` — follow this for application classes, controllers, and services.
- Controllers live in `controller` subpackage and return POJOs or `ResponseEntity`.
- Keep configuration in `application.properties`. Avoid hard-coding environment values in controllers.

Integration & external dependencies
- Uses `spring-boot-starter-web` for REST endpoints. Add other Spring starters to `pom.xml` as needed.

Developer workflow tips for agents
- When adding endpoints, include an integration test under `src/test/java/com/example/demo` that boots the Spring context.
- Preserve existing files (e.g., do not remove `src/Main.java` unless migrating it into the package). If migrating, move into `com.example.demo` package and update the signature.

Files added by the agent
- `pom.xml` — Maven manifest with Spring Boot.
- `src/main/java/com/example/demo/SampleApplication.java` — Spring Boot application class.
- `src/main/java/com/example/demo/controller/GreetingController.java` — example REST controller.
- `src/main/resources/application.properties` — empty default file.

If you need more context
- Open `src/Main.java` to see the original seed. For Spring Boot work, use the files listed above as canonical locations.

Minimal example request
- GET http://localhost:8080/api/greeting?name=Alice → { "id": 1, "content": "Hello, Alice!" }

Keep changes minimal and add tests to prove behavior.

