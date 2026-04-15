package com.tapiceria.controller;

import com.tapiceria.dto.PortfolioDTO;
import com.tapiceria.dto.ProductDTO;
import com.tapiceria.service.ContactService;
import com.tapiceria.service.ImageService;
import com.tapiceria.service.PaymentService;
import com.tapiceria.service.PortfolioService;
import com.tapiceria.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ProductService productService;
    private final PortfolioService portfolioService;
    private final ContactService contactService;
    private final ImageService imageService;
    private final PaymentService paymentService;

    @GetMapping("/products")
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PostMapping("/products")
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO dto) {
        return ResponseEntity.ok(productService.createProduct(dto));
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id, @RequestBody ProductDTO dto) {
        return ResponseEntity.ok(productService.updateProduct(id, dto));
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/portfolio")
    public ResponseEntity<List<PortfolioDTO>> getAllPortfolio() {
        return ResponseEntity.ok(portfolioService.getAllPortfolioAdmin());
    }

    @PostMapping("/portfolio")
    public ResponseEntity<PortfolioDTO> createPortfolio(@RequestBody PortfolioDTO dto) {
        return ResponseEntity.ok(portfolioService.createPortfolio(dto));
    }

    @PutMapping("/portfolio/{id}")
    public ResponseEntity<PortfolioDTO> updatePortfolio(@PathVariable Long id, @RequestBody PortfolioDTO dto) {
        return ResponseEntity.ok(portfolioService.updatePortfolio(id, dto));
    }

    @DeleteMapping("/portfolio/{id}")
    public ResponseEntity<Void> deletePortfolio(@PathVariable Long id) {
        portfolioService.deletePortfolio(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/portfolio/{id}/images")
    public ResponseEntity<PortfolioDTO> addImageToPortfolio(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {
        try {
            String imageUrl = imageService.uploadImage(file, "portfolio");
            return ResponseEntity.ok(portfolioService.addImageToPortfolio(id, imageUrl));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/products/upload-image")
    public ResponseEntity<Map<String, String>> uploadProductImage(
            @RequestParam("file") MultipartFile file) {
        try {
            String imageUrl = imageService.uploadImage(file, "products");
            return ResponseEntity.ok(Map.of("url", imageUrl));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/contact-messages")
    public ResponseEntity<List<Map<String, Object>>> getMessages() {
        return ResponseEntity.ok(contactService.getAllMessages());
    }

    @PutMapping("/contact-messages/{id}/read")
    public ResponseEntity<Map<String, Object>> markMessageRead(@PathVariable Long id) {
        return ResponseEntity.ok(contactService.markAsRead(id));
    }

    @DeleteMapping("/contact-messages/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        contactService.deleteMessage(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/orders")
    public ResponseEntity<List<Map<String, Object>>> getOrders() {
        return ResponseEntity.ok(paymentService.getAllOrders());
    }
}