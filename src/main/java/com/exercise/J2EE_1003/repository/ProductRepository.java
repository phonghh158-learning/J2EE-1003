package com.exercise.J2EE_1003.repository;

import com.exercise.J2EE_1003.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
