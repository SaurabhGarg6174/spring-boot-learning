package com.example.learning.controller;

import com.example.learning.dto.MessageResponse;
import com.example.learning.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller exposing a greeting endpoint.
 * We inject MessageService via constructor injection (best practice).
 */
@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService messageService;

    // Spring Boot automatically autowires constructor dependencies
    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/greet")
    public ResponseEntity<MessageResponse> greet(@RequestParam(defaultValue = "World") String name) {
        String greeting = messageService.getGreeting(name);
        return ResponseEntity.ok(new MessageResponse(greeting, "Spring Boot 4"));
    }
}
