package com.customer.servicethirdparty.service;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Service
@RequiredArgsConstructor
@Slf4j
public class ThirdPartyApiService {

    @Value("${third-party.api.base-url}")
    private String baseUrl;

    private final WebClient.Builder webClientBuilder;

    public VerificationResult verifyWithExternalApi(String name, String email) {
        try {
            log.info("Calling external 3rd party API for verification");

            WebClient webClient = webClientBuilder
                .baseUrl(baseUrl)
                .build();

            // Mock external API call
            // In real scenario, this would be:
            // webClient.post()
            //     .uri("/verify")
            //     .bodyValue(Map.of("name", name, "email", email))
            //     .retrieve()
            //     .bodyToMono(VerificationResponse.class)
            //     .block(Duration.ofSeconds(10));

            // Simulating external API response
            VerificationResult result = mockExternalApiCall(name, email);

            log.info("External API verification result: {}", result);
            return result;

        } catch (Exception e) {
            log.error("Error calling external API", e);
            return VerificationResult.builder()
                .verified(false)
                .message("Error: " + e.getMessage())
                .externalId(null)
                .build();
        }
    }

    private VerificationResult mockExternalApiCall(String name, String email) {
        // Simulate network delay
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Mock validation
        boolean isValid = name != null && !name.isBlank()
            && email != null && email.contains("@")
            && !email.startsWith("blocked");

        return VerificationResult.builder()
            .verified(isValid)
            .message(isValid ? "Customer verified by external API" : "Invalid customer data")
            .externalId(isValid ? "EXT-" + System.currentTimeMillis() : null)
            .build();
    }

    @Data
    @lombok.Builder
    @lombok.NoArgsConstructor
    @lombok.AllArgsConstructor
    public static class VerificationResult {
        private boolean verified;
        private String message;
        private String externalId;
    }
}
