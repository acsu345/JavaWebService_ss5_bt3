package org.example.session05.bt3.repository;

import org.example.session05.bt3.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository("productRepositoryBt3")
public interface ProductRepository extends JpaRepository<Product, Long> {
}
