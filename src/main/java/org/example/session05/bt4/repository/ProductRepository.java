package org.example.session05.bt4.repository;

import org.example.session05.bt4.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository("productRepositoryBt4")
public interface ProductRepository extends JpaRepository<Product, Long> {
}
