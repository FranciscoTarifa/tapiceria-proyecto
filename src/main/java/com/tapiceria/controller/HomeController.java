package com.tapiceria.controller;

import com.tapiceria.service.PortfolioService;
import com.tapiceria.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ProductService productService;
    private final PortfolioService portfolioService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", productService.getAllActiveProducts());
        model.addAttribute("portfolioItems", portfolioService.getAllPortfolio());
        return "index";
    }

    @GetMapping("/portfolio")
    public String portfolio(Model model) {
        model.addAttribute("portfolioItems", portfolioService.getAllPortfolio());
        return "portfolio";
    }

    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("products", productService.getAllActiveProducts());
        return "products";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
}