package com.example.fullstack3;

import com.example.fullstack3.model.ProductModel;
import com.example.fullstack3.repository.ProductRepository;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "API de Inventario - SmartLogix", version = "1.0", description = "Microservicio para la gestión y sincronización de stock multibodega"))
public class InventoryApp {

    public static void main(String[] args) {
        SpringApplication.run(InventoryApp.class, args);
    }

    @Bean
    CommandLineRunner initDatabase(ProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new ProductModel("LAP-001", "Laptop Gamer", 1500.00, 10, 1L, "PROV-A"));
                repository.save(new ProductModel("TEC-002", "Teclado Mecánico", 80.50, 50, 1L, "PROV-A"));
                repository.save(new ProductModel("MON-003", "Monitor 4K", 350.00, 20, 2L, "PROV-B"));
                System.out.println("Datos de prueba insertados: Inventario inicializado.");
            }
            {System.out.println(" Swagger UI : http://localhost:9090/swagger-ui/index.html ");}
        };
    }
}