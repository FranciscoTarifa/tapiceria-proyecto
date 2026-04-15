package com.tapiceria.config;

import com.tapiceria.model.AdminUser;
import com.tapiceria.model.Product;
import com.tapiceria.model.PortfolioItem;
import com.tapiceria.model.PortfolioImage;
import com.tapiceria.repository.AdminRepository;
import com.tapiceria.repository.ProductRepository;
import com.tapiceria.repository.PortfolioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final ProductRepository productRepository;
    private final PortfolioRepository portfolioRepository;
    private final PasswordEncoder passwordEncoder;
    
    // Unsplash Images
    private final String IMG_HERO = "https://images.unsplash.com/photo-1540574163026-643ea20d25b5?q=80&w=2000&auto=format&fit=crop";
    private final String IMG_PROD1 = "https://images.unsplash.com/photo-1598300042247-d088f8ab3a91?q=80&w=800&auto=format&fit=crop";
    private final String IMG_PROD2 = "https://images.unsplash.com/photo-1493663284031-b7e3aefcae8e?q=80&w=800&auto=format&fit=crop";
    private final String IMG_PORT1 = "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?q=80&w=800&auto=format&fit=crop";
    private final String IMG_PORT2 = "https://images.unsplash.com/photo-1586023492125-27b2c045efd7?q=80&w=800&auto=format&fit=crop";

    @Override
    public void run(String... args) throws Exception {
        if (adminRepository.count() == 0) {
            AdminUser admin = AdminUser.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .build();
            adminRepository.save(admin);
            log.info("Usuario admin creado con password: admin123");
        }
        
        if (productRepository.count() == 0) {
            Product p1 = Product.builder().name("Sillón Clásico Velvet").description("Sillón restaurado con tela velvet premium de alto tránsito.").price(new java.math.BigDecimal("120000.00")).imageUrl(IMG_PROD1).category("Sillones").active(true).build();
            Product p2 = Product.builder().name("Sofá Minimalista Modular").description("Diseño a medida encastrado en lino anti-desgarro.").price(new java.math.BigDecimal("250000.00")).imageUrl(IMG_PROD2).category("Sofás").active(true).build();
            productRepository.save(p1);
            productRepository.save(p2);
            log.info("Productos de prueba generados.");
        }
        
        if (portfolioRepository.count() == 0) {
            PortfolioItem port1 = PortfolioItem.builder().title("Restauración Luis XV").description("Renovación completa de silla Luis XV con resortes originales y laca.").clientName("Familia Gómez").build();
            PortfolioImage portImg1 = PortfolioImage.builder().imageUrl(IMG_PORT1).displayOrder(0).portfolioItem(port1).build();
            port1.getImages().add(portImg1);
            
            PortfolioItem port2 = PortfolioItem.builder().title("Respaldo Capitoné").description("Fabricación desde cero de respaldo capitoné 2 plazas.").clientName("Hotel Del Valle").build();
            PortfolioImage portImg2 = PortfolioImage.builder().imageUrl(IMG_PORT2).displayOrder(0).portfolioItem(port2).build();
            port2.getImages().add(portImg2);
            
            portfolioRepository.save(port1);
            portfolioRepository.save(port2);
            log.info("Portfolio de prueba generado.");
        }
    }
}