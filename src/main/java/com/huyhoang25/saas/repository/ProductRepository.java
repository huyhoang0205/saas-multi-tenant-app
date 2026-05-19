package com.huyhoang25.saas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.huyhoang25.saas.entity.Product;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, String> {

    Optional<Product> findByReferenceIgnoreCase(String reference);
}
