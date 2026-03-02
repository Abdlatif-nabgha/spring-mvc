package com.nabgha.demomvc;

import com.nabgha.demomvc.entities.Product;
import com.nabgha.demomvc.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoMvcApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoMvcApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ProductRepository productRepository) {
		return args -> {
			productRepository.save(Product.builder()
					.name("Computer")
					.price(15000.00)
					.quantity(10)
					.build()
			);
			productRepository.save(Product.builder()
					.name("Phone")
					.price(10000.00)
					.quantity(10)
					.build()
			);
			productRepository.save(Product.builder()
					.name("Server")
					.price(500000.00)
					.quantity(1)
					.build()
			);
			productRepository.findAll()
					.forEach(
                            System.out::println
					);
		};
	}
}
