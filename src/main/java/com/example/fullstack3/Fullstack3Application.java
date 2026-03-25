package com.example.fullstack3;

import com.example.fullstack3.model.Product;
import com.example.fullstack3.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class Fullstack3Application {

	private final Environment environment;

	public Fullstack3Application(Environment environment) {
		this.environment = environment;
	}

	public static void main(String[] args) {
		SpringApplication.run(Fullstack3Application.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(ProductRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				repository.save(new Product("Laptop Gamer", 10, 1500.00));
				repository.save(new Product("Teclado Mecánico", 50, 80.50));
				repository.save(new Product("Monitor 4K", 20, 350.00));
				System.out.println("✅ Se generaron 3 productos de prueba en la base de datos.");
			}
		};
	}

	@EventListener(ApplicationReadyEvent.class)
	public void onApplicationReady() {
		String port = environment.getProperty("server.port", "8080");
		System.out.println("\n----------------------------------------------------------");
		System.out.println("🚀 Aplicación iniciada correctamente en el puerto: " + port);
		System.out.println("----------------------------------------------------------\n");
	}
}