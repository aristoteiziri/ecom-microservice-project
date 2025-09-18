package com.blackseatechnology.inventory_service;

import com.blackseatechnology.inventory_service.entities.Product;
import com.blackseatechnology.inventory_service.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner init(ProductRepository productRepository) {
		return args -> {
			productRepository.save(Product.builder()
							.code(UUID.randomUUID().toString())
							.name("Ordinateur")
							.price(6500.0)
							.quantity(5)
					.build());
			productRepository.save(Product.builder()
					.code(UUID.randomUUID().toString())
							.name("Imprimante")
							.price(1200.0)
							.quantity(15)
					.build());
			productRepository.save(Product.builder()
					.code(UUID.randomUUID().toString())
							.name("Smartphone")
							.price(3200.0)
							.quantity(25)
					.build());
			productRepository.save(Product.builder()
					.code(UUID.randomUUID().toString())
							.name("Tablette")
							.price(2200.0)
							.quantity(8)
					.build());

			productRepository.findAll().forEach(c->
					{
						System.out.println("==============================");
						System.out.println(c.getId());
						System.out.println(c.getCode());
						System.out.println(c.getName());
						System.out.println(c.getPrice());
						System.out.println(c.getQuantity());
						System.out.println("==============================");
					}
					);
	};

	}
}
