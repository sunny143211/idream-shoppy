package com.shopping.idreamshoppy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopping.idreamshoppy.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
  Category findByName(String name);

  boolean existsByName(String name);
}
