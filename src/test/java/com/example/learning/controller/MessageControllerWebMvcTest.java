package com.example.learning.controller;

import com.example.learning.service.MessageService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 2. Spring WebMvc Slice Test (Modern `@MockitoBean` approach)
 * 
 * This test uses Spring Boot's `@WebMvcTest` to bootstrap ONLY the web layer (MessageController).
 * Instead of loading the full application context or the service layer, we override the
 * service bean in the Spring ApplicationContext with a Mockito mock using `@MockitoBean`.
 * 
 * Note: `@MockitoBean` is the modern replacement for the deprecated `@MockBean` in Spring Boot 3.4 / 4.x.
 */
@WebMvcTest(MessageController.class)
class MessageControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc; // Used to perform REST calls and assert JSON results

    @MockitoBean
    private MessageService messageService; // Registers a mock in Spring context, overriding the actual bean

    @Test
    @DisplayName("GET /api/messages/greet should return mock response via MockMvc")
    void shouldReturnGreetingFromWebLayer() throws Exception {
        // GIVEN - Setup mock stub
        String mockGreeting = "Web Mock Hello, World!";
        when(messageService.getGreeting("World")).thenReturn(mockGreeting);

        // WHEN & THEN - Perform API request and assert response
        mockMvc.perform(get("/api/messages/greet")
                .param("name", "World"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(mockGreeting))
                .andExpect(jsonPath("$.sender").value("Spring Boot 4"));

        // VERIFY - Verify mock interaction
        verify(messageService, times(1)).getGreeting("World");
    }
}
