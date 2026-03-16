package com.exercise.J2EE_1003.repository;

import com.exercise.J2EE_1003.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
