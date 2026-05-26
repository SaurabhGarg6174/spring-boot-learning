package com.example.learning.controller;

import com.example.learning.dto.MessageResponse;
import com.example.learning.service.MessageService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

/**
 * 1. Pure Mockito Unit Test
 * 
 * This test uses JUnit 5's MockitoExtension. It is extremely fast because it does NOT
 * spin up any Spring Boot context. It isolates the unit of work (MessageController) and
 * replaces its dependency (MessageService) with a Mockito mock.
 */
@ExtendWith(MockitoExtension.class)
class MessageControllerUnitTest {

    @Mock
    private MessageService messageService; // Mockito automatically creates a mock instance of MessageService

    @InjectMocks
    private MessageController messageController; // Mockito automatically injects the mock into the controller

    @Test
    @DisplayName("Should return mock greeting from MessageService using custom name")
    void shouldReturnGreetingFromMockedService() {
        // GIVEN - Setup behavior for our mock service (Stubbing)
        String mockGreeting = "Mocked Hello, Saurabh!";
        when(messageService.getGreeting("Saurabh")).thenReturn(mockGreeting);

        // WHEN - Execute the controller method
        ResponseEntity<MessageResponse> response = messageController.greet("Saurabh");

        // THEN - Assert the response details
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().message()).isEqualTo(mockGreeting);
        assertThat(response.getBody().sender()).isEqualTo("Spring Boot 4");

        // VERIFY - Confirm that the service method was invoked exactly once with "Saurabh"
        verify(messageService, times(1)).getGreeting("Saurabh");
        verifyNoMoreInteractions(messageService);
    }
}
