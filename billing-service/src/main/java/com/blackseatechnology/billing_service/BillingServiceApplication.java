package com.blackseatechnology.billing_service;

import com.blackseatechnology.billing_service.entities.Bill;
import com.blackseatechnology.billing_service.entities.ProductItem;
import com.blackseatechnology.billing_service.feing.CustomerRestClient;
import com.blackseatechnology.billing_service.feing.ProductRestClient;
import com.blackseatechnology.billing_service.model.Customer;
import com.blackseatechnology.billing_service.model.Product;
import com.blackseatechnology.billing_service.repository.BillRepository;
import com.blackseatechnology.billing_service.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.Date;
import java.util.Random;


@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BillingServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(
			BillRepository billRepository,
			ProductItemRepository productItemRepository,
			CustomerRestClient customerRestClient,
			ProductRestClient productRestClient) {

		Collection<Customer> customers = customerRestClient.getAllCustomers().getContent();
		Collection<Product> products = productRestClient.getAllProducts().getContent();

		return args -> {
			System.out.println("************* DEBUT *************");
			System.out.println("****** Customer size"+customers.toArray().length);
			customers.forEach(customer -> {
				Bill bill = Bill.builder()
						.billingDate(new Date())
						.customerId(customer.getId())
						.build();
				billRepository.save(bill);

				products.forEach(product -> {
					int quantity = 1 + new Random().nextInt(10);
					Double price = product.getPrice();
					ProductItem productItem = ProductItem.builder()
							.productId(product.getId())
							.unitPrice(price)
							.totalPrice(price*quantity)
							//.quantity((int)(1+Math.random()*100))
							.quantity(quantity)
							.bill(bill)
							.build();
					productItemRepository.save(productItem);
				});
			});
			System.out.println("************* FIN *************");
		};
	}
}
