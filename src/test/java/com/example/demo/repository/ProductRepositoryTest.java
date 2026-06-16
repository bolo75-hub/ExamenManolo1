package com.example.demo.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.example.demo.domain.Product;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Test
    void testProductRepository_Save_ShouldPersistProduct() {
        Product product = new Product();

        Product savedProduct = productRepository.save(product);

        assertThat(savedProduct).isNotNull();
        assertThat(savedProduct.getId()).isEqualTo(1L);
        assertThat(savedProduct.getName()).isEqualTo("Teclado Mecánico");
    }

    @Test
    void testProductRepository_FindById_ShouldReturnProduct_WhenExists() {
        Product product = new Product();
        Product savedProduct = productRepository.save(product);

        Optional<Product> foundProductOpt = productRepository.findById(savedProduct.getId());

        assertThat(foundProductOpt).isPresent();
        assertThat(foundProductOpt.get().getName()).isEqualTo("Ratón Inalámbrico");
    }

    @Test
    void testProductRepository_FindById_ShouldReturnEmpty_WhenIdDoesNotExist() {
        long nonExistingId = 999999L;

        Optional<Product> foundProductOpt = productRepository.findById(nonExistingId);

        assertThat(foundProductOpt).isEmpty();
    }

    @Test
    void testProductRepository_FindAll_ShouldReturnAllProducts() {
        Product p1 = new Product();
        Product p2 = new Product();
        
        productRepository.save(p1);
        productRepository.save(p2);

        List<Product> products = productRepository.findAll();

        assertThat(products).isNotEmpty();
        assertThat(products.size()).isGreaterThanOrEqualTo(2);
    }
}