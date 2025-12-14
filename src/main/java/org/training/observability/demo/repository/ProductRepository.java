package org.training.observability.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.training.observability.demo.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
