package org.example.session05.bt4.controller;

import jakarta.validation.Valid;
import org.example.session05.bt4.entity.Product;
import org.example.session05.bt4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController("productControllerBt4")
@RequestMapping("/bt4/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        Product savedProduct = productRepository.save(product);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @Valid @RequestBody Product productDetails) {
        // PUT yêu cầu gửi đầy đủ name và price (đã được check bởi @Valid)
        return productRepository.findById(id)
                .map(product -> {
                    product.setName(productDetails.getName());
                    product.setPrice(productDetails.getPrice());
                    return ResponseEntity.ok(productRepository.save(product));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Product> partialUpdateProduct(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return productRepository.findById(id)
                .map(product -> {
                    if (updates.containsKey("name")) {
                        String name = (String) updates.get("name");
                        if (StringUtils.hasText(name)) {
                            product.setName(name);
                        } else {
                            return ResponseEntity.badRequest().<Product>build();
                        }
                    }
                    if (updates.containsKey("price")) {
                        try {
                            Double price = Double.valueOf(updates.get("price").toString());
                            if (price > 0) {
                                product.setPrice(price);
                            } else {
                                return ResponseEntity.badRequest().<Product>build();
                            }
                        } catch (NumberFormatException e) {
                            return ResponseEntity.badRequest().<Product>build();
                        }
                    }
                    return ResponseEntity.ok(productRepository.save(product));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
