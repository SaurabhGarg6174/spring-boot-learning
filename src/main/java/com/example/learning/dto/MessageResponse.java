package com.example.learning.dto;

/**
 * A modern Java Record representing a greeting response.
 * Records are an excellent fit for DTOs, providing immutable, clean data carriers
 * without the boilerplate of standard Java classes or Lombok.
 */
public record MessageResponse(String message, String sender) {}
