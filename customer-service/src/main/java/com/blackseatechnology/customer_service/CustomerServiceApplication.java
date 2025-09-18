package com.blackseatechnology.customer_service;

import com.blackseatechnology.customer_service.config.CustomerConfigParams;
import com.blackseatechnology.customer_service.entities.Customer;
import com.blackseatechnology.customer_service.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
// Permet d'activer la prise en charge des propriétés de configuration
@EnableConfigurationProperties(CustomerConfigParams.class)
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner init(CustomerRepository customerRepository) {
		return args -> {
			customerRepository.save(Customer.builder()
							.name("Franck")
							.email("franckiziri@gmail.com")
					.build());
			customerRepository.save(Customer.builder()
					.name("Maicha")
					.email("maichaiziri@gmail.com")
					.build());
			customerRepository.save(Customer.builder()
					.name("Ruth")
					.email("ruthiziri@gmail.com")
					.build());

			customerRepository.findAll().forEach(c->
					{
						System.out.println("==============================");
						System.out.println(c.getId());
						System.out.println(c.getName());
						System.out.println(c.getEmail());
						System.out.println("==============================");
					}
					);
	};

	}
}
