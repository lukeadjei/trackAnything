package com.lukeadjei.pagewatcher;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Starting point of the whole app. The annotation turns on Spring's default setup and makes it scan
 * this package, and the packages inside it, for labelled classes such as controllers and services.
 */
@SpringBootApplication
public class BackendApplication {

	// Java runs this first. It starts Spring and the built-in web server on port 8080.
	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}

}
