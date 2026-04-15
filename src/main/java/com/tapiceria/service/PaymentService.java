package com.tapiceria.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tapiceria.model.Order;
import com.tapiceria.model.Product;
import com.tapiceria.repository.OrderRepository;
import com.tapiceria.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Value("${mercadopago.access-token}")
    private String accessToken;

    @Value("${app.base-url:http://localhost:8080}")
    private String baseUrl;

    private static final String MP_API_URL = "https://api.mercadopago.com";

    @Transactional
    public Map<String, Object> createPreference(Long productId, String customerEmail, String customerName, String customerPhone) {
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + productId));

        Order order = Order.builder()
            .product(product)
            .customerEmail(customerEmail)
            .customerName(customerName)
            .customerPhone(customerPhone)
            .status("pending")
            .amount(product.getPrice())
            .build();
        order = orderRepository.save(order);

        try {
            Map<String, Object> preference = new HashMap<>();
            preference.put("external_reference", order.getId().toString());
            preference.put("notification_url", baseUrl + "/api/payments/webhook");
            
            Map<String, Object> payer = new HashMap<>();
            payer.put("email", customerEmail);
            preference.put("payer", payer);
            
            List<Map<String, Object>> items = new ArrayList<>();
            Map<String, Object> item = new HashMap<>();
            item.put("title", product.getName());
            item.put("description", product.getDescription());
            item.put("quantity", 1);
            item.put("unit_price", product.getPrice().doubleValue());
            item.put("currency_id", "ARS");
            items.add(item);
            preference.put("items", items);
            
            Map<String, Object> backUrls = new HashMap<>();
            backUrls.put("success", baseUrl + "/api/payments/success");
            backUrls.put("pending", baseUrl + "/api/payments/pending");
            backUrls.put("failure", baseUrl + "/api/payments/failure");
            preference.put("back_urls", backUrls);

            ObjectMapper mapper = new ObjectMapper();
            String jsonBody = mapper.writeValueAsString(preference);

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(MP_API_URL + "/checkout/preferences"))
                .header("Authorization", "Bearer " + accessToken)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

            HttpResponse<String> response = client.send(request, 
                HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200 || response.statusCode() == 201) {
                Map<String, Object> result = mapper.readValue(response.body(), Map.class);
                String preferenceId = (String) result.get("id");
                
                order.setMpPreferenceId(preferenceId);
                orderRepository.save(order);

                Map<String, Object> returnValue = new HashMap<>();
                returnValue.put("preferenceId", preferenceId);
                returnValue.put("initPoint", result.get("init_point"));
                returnValue.put("orderId", order.getId());
                
                return returnValue;
            }
            
            log.error("Error creating MercadoPago preference: {}", response.body());
            throw new RuntimeException("Error creating payment preference: " + response.body());
            
        } catch (Exception e) {
            log.error("Error creating preference", e);
            throw new RuntimeException("Error creating preference: " + e.getMessage());
        }
    }

    public void updateOrderStatus(String preferenceId, String status, String paymentId) {
        Order order = orderRepository.findByMpPreferenceId(preferenceId)
            .orElseThrow(() -> new RuntimeException("Orden no encontrada"));
        
        order.setStatus(status);
        if (paymentId != null) {
            order.setMpPaymentId(paymentId);
        }
        orderRepository.save(order);
    }

    public List<Map<String, Object>> getAllOrders() {
        return orderRepository.findAll().stream()
            .map(this::orderToMap)
            .toList();
    }

    private Map<String, Object> orderToMap(Order order) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", order.getId());
        map.put("productName", order.getProduct() != null ? order.getProduct().getName() : null);
        map.put("customerEmail", order.getCustomerEmail());
        map.put("customerName", order.getCustomerName());
        map.put("status", order.getStatus());
        map.put("amount", order.getAmount());
        map.put("mpPreferenceId", order.getMpPreferenceId());
        map.put("mpPaymentId", order.getMpPaymentId());
        map.put("createdAt", order.getCreatedAt().toString());
        return map;
    }
}