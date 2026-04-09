/*
package com.example.demo.repository;

import com.example.demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}*/

package com.example.demo.repository;
import com.example.demo.model.Product;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface ProductRepository extends JpaRepository<Product , Long> {
    Optional<Product> findByName(String name);
    List<Product> findByNameContaining(String name);

    List<Product> findByPriceGreaterThan(double priceIsGreaterThan);

    List<Product> findAllByCategoryId(Long categoryId);

}