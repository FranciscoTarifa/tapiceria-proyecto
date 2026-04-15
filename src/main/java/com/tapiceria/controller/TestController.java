package com.tapiceria.controller;

import com.tapiceria.model.Product;
import com.tapiceria.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/test/products")
@RequiredArgsConstructor
@Slf4j
public class TestController {

    private final ProductRepository productRepository;

    @GetMapping
    public ResponseEntity<List<Product>> getTestProducts() {
        log.info("Test GET a Supabase DB - Buscando todos los productos");
        try {
            List<Product> products = productRepository.findAll();
            log.info("Supabase respondió correctamente. Cantidad de productos encontrados: {}", products.size());
            return ResponseEntity.ok(products);
        } catch (Exception e) {
            log.error("Fallo la lectura en Supabase: {}", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<Product> createTestProduct(@RequestBody Product product) {
        log.info("Test POST a Supabase DB - Intentando insertar nuevo producto: {}", product.getName());
        try {
            // Valores por defecto requeridos por la entidad
            product.setActive(true);
            if (product.getCategory() == null) product.setCategory("Prueba POST");
            
            Product savedProduct = productRepository.save(product);
            log.info("Inserción exitosa en Supabase! Nuevo ID generado: {}", savedProduct.getId());
            return ResponseEntity.ok(savedProduct);
        } catch (Exception e) {
            log.error("Fallo la escritura en Supabase: {}", e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }
}
