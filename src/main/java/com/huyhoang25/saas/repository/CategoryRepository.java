package com.huyhoang25.saas.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.huyhoang25.saas.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, String> {

    Optional<Category> findByNameIgnoreCase(String name);

}
