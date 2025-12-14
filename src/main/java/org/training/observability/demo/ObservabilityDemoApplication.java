package org.training.observability.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.training.observability.demo.entities.Product;
import org.training.observability.demo.repository.ProductRepository;

@SpringBootApplication
public class ObservabilityDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ObservabilityDemoApplication.class, args);
	}
    @Bean
    CommandLineRunner aCommandLineRunner (ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder().name("AAA").price(11111).build());
            productRepository.save(Product.builder().name("BBB").price(222).build());
            productRepository.save(Product.builder().name("CCC").price(333).build());
            productRepository.findAll().forEach(System.out::println);
        } ;
    }
}
