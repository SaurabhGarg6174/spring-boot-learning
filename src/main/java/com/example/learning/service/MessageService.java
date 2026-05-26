package com.example.learning.service;

import org.springframework.stereotype.Service;

/**
 * A standard Spring Service layer class that handles business logic.
 * We will mock this class when testing the controller layer.
 */
@Service
public class MessageService {

    public String getGreeting(String name) {
        // Imagine this does heavy processing, calls external APIs, or queries a database.
        return "Hello, " + name + "!";
    }
}
