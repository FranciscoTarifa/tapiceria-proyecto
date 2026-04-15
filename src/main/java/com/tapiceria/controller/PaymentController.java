package com.tapiceria.controller;

import com.tapiceria.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/create-preference")
    public ResponseEntity<Map<String, Object>> createPreference(@RequestBody Map<String, String> data) {
        Long productId = Long.parseLong(data.get("productId"));
        String customerEmail = data.get("customerEmail");
        String customerName = data.getOrDefault("customerName", "");
        String customerPhone = data.getOrDefault("customerPhone", "");

        Map<String, Object> result = paymentService.createPreference(
            productId, customerEmail, customerName, customerPhone
        );
        return ResponseEntity.ok(result);
    }

    @GetMapping("/success")
    public ResponseEntity<Void> success(
            @RequestParam("collection_id") String paymentId,
            @RequestParam("external_reference") String externalReference) {
        paymentService.updateOrderStatus(externalReference, "approved", paymentId);
        return ResponseEntity.status(302)
            .location(URI.create("/?payment=success&order=" + externalReference))
            .build();
    }

    @GetMapping("/pending")
    public ResponseEntity<Void> pending(@RequestParam("external_reference") String externalReference) {
        paymentService.updateOrderStatus(externalReference, "pending", null);
        return ResponseEntity.status(302)
            .location(URI.create("/?payment=pending"))
            .build();
    }

    @GetMapping("/failure")
    public ResponseEntity<Void> failure(@RequestParam("external_reference") String externalReference) {
        paymentService.updateOrderStatus(externalReference, "rejected", null);
        return ResponseEntity.status(302)
            .location(URI.create("/?payment=failure"))
            .build();
    }

    @PostMapping("/webhook")
    public ResponseEntity<Void> webhook(@RequestBody Map<String, Object> payload) {
        String topic = (String) payload.get("topic");
        if ("payment".equals(topic)) {
            String paymentId = payload.get("resource").toString();
            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.mercadopago.com/v1/payments/" + paymentId))
                    .header("Authorization", "Bearer " + System.getenv("MERCADOPAGO_ACCESS_TOKEN"))
                    .GET()
                    .build();
                HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return ResponseEntity.ok().build();
    }
}