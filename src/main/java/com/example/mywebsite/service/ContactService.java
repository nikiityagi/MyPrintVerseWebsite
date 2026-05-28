package com.example.mywebsite.service;

import com.example.mywebsite.dto.ContactRequest;
import com.example.mywebsite.entity.ContactMessage;
import com.example.mywebsite.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactMessageRepository contactRepo;

    public Map<String, String> submitContact(ContactRequest req) {
        ContactMessage msg = ContactMessage.builder()
                .name(req.getName())
                .email(req.getEmail())
                .message(req.getMessage())
                .build();

        contactRepo.save(msg);

        return Map.of("message", "Thank you! We'll get back to you soon.");
    }
}
