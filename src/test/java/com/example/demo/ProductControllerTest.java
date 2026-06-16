package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.demo.controller.ProductController;
import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;

@ExtendWith(MockitoExtension.class)
public class ProductControllerTest {

    @Mock
    private ProductService productService; // Simulamos el servicio de productos

    @Mock
    private Product productoSimulado; // Simulamos el producto para saltarnos el constructor

    @InjectMocks
    private ProductController productController; // Inyectamos en el controlador de productos

    @Test
    public void testGetProductController() {
        // Simulamos que el servicio devuelve el producto al buscar por ID 1
        when(productService.getProduct(1L)).thenReturn(productoSimulado);

        // Ejecutamos el método del controlador
        Product resultado = productController.getProduct(1L);

        assertNotNull(resultado);
    }

    @Test
    public void testCreateProductController() {
        // Simulamos que el servicio guarda y devuelve el producto
        when(productService.saveProduct(productoSimulado)).thenReturn(productoSimulado);

        // Ejecutamos el método del controlador
        Product resultado = productController.createProduct(productoSimulado);

        assertNotNull(resultado);
    }

    @Test
    public void testGetAllProductsController() {
        List<Product> listaSimulada = new ArrayList<>();
        listaSimulada.add(productoSimulado);

        // Simulamos que el servicio devuelve la lista de productos
        when(productService.getAllProducts()).thenReturn(listaSimulada);

        // Ejecutamos el método del controlador
        List<Product> resultado = productController.getAllProducts();

        assertEquals(1, resultado.size());
    }
}