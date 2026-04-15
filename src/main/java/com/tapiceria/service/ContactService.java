package com.tapiceria.service;

import com.tapiceria.model.ContactMessage;
import com.tapiceria.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactRepository contactRepository;

    @Transactional
    public Map<String, Object> saveMessage(Map<String, String> data) {
        ContactMessage message = ContactMessage.builder()
            .name(data.get("name"))
            .email(data.get("email"))
            .phone(data.get("phone"))
            .message(data.get("message"))
            .build();
        
        message = contactRepository.save(message);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Mensaje enviado correctamente");
        response.put("id", message.getId());
        return response;
    }

    public List<Map<String, Object>> getAllMessages() {
        return contactRepository.findAll().stream()
            .map(this::toMap)
            .collect(Collectors.toList());
    }

    public List<Map<String, Object>> getUnreadMessages() {
        return contactRepository.findByReadFalseOrderByCreatedAtDesc().stream()
            .map(this::toMap)
            .collect(Collectors.toList());
    }

    @Transactional
    public Map<String, Object> markAsRead(Long id) {
        ContactMessage message = contactRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Mensaje no encontrado: " + id));
        
        message.setRead(true);
        contactRepository.save(message);
        
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Mensaje marcado como leído");
        return response;
    }

    @Transactional
    public void deleteMessage(Long id) {
        contactRepository.deleteById(id);
    }

    private Map<String, Object> toMap(ContactMessage message) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", message.getId());
        map.put("name", message.getName());
        map.put("email", message.getEmail());
        map.put("phone", message.getPhone());
        map.put("message", message.getMessage());
        map.put("read", message.getRead());
        map.put("createdAt", message.getCreatedAt().toString());
        return map;
    }
}