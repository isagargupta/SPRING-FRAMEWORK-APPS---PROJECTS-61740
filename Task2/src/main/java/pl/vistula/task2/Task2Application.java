package pl.vistula.task2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Task2 REST API application.
 * This application demonstrates a complete REST API with CRUD operations
 * using Spring Boot, Spring Data JPA, and H2 in-memory database.
 */
@SpringBootApplication
public class Task2Application {

	public static void main(String[] args) {
		SpringApplication.run(Task2Application.class, args);
	}
}

