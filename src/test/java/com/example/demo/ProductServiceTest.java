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

import com.example.demo.domain.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductServiceImpl; // 👈 1. CAMBIADO: Importamos la clase Impl

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository; // Simulamos el repositorio

    @Mock
    private Product productoSimulado; // Simulamos el producto para evitar el "new Product()"

    @InjectMocks
    private ProductServiceImpl productService; // 👈 2. CAMBIADO: Apuntamos a la clase real (ProductServiceImpl)

    @Test
    public void testSaveProduct() {
        // 1. Simulamos lo que hace el repositorio: cuando le manden el producto simulado, que lo devuelva
        when(productRepository.save(productoSimulado)).thenReturn(productoSimulado);

        // 2. Ejecutamos el método de tu servicio
        Product resultado = productService.saveProduct(productoSimulado);

        // 3. Comprobamos que el servicio responde correctamente y no es nulo
        assertNotNull(resultado);
    }

    @Test
    public void testGetAllProducts() {
        // 1. Preparamos una lista simulada y le metemos el producto mockeado
        List<Product> listaSimulada = new ArrayList<>();
        listaSimulada.add(productoSimulado);

        // 2. Simulamos que el repositorio devuelve esa lista al hacer .findAll()
        when(productRepository.findAll()).thenReturn(listaSimulada);

        // 3. Ejecutamos el método de tu servicio
        List<Product> resultado = productService.getAllProducts();

        // 4. Comprobamos que la lista tiene exactamente 1 elemento
        assertEquals(1, resultado.size());
    }
}