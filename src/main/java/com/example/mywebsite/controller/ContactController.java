package com.example.mywebsite.controller;

import com.example.mywebsite.dto.ContactRequest;
import com.example.mywebsite.entity.ContactMessage;
import com.example.mywebsite.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactController {

    private final ContactMessageRepository contactRepo;

    // POST /api/contact
    @PostMapping
    public ResponseEntity<?> submitContact(@RequestBody ContactRequest req) {
        ContactMessage msg = ContactMessage.builder()
                .name(req.getName())
                .email(req.getEmail())
                .message(req.getMessage())
                .build();

        contactRepo.save(msg);

        return ResponseEntity.ok(Map.of(
                "message", "Thank you! We'll get back to you soon."
        ));
    }
}
