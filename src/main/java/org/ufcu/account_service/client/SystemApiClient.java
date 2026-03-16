package org.ufcu.account_service.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.ufcu.account_service.dto.SystemApiPayload;

@Component
@Slf4j
public class SystemApiClient {

    private final RestTemplate restTemplate;
    private final String sapiUrl;

    // ✅ Constructor injection — @Value is used to inject the URL from application properties
    public SystemApiClient(RestTemplate restTemplate,
                           @Value("${sapi.url}") String sapiUrl) {
        this.restTemplate = restTemplate;
        this.sapiUrl = sapiUrl;
    }

    public ResponseEntity<String> createAccount(SystemApiPayload payload) {
        log.info("Calling System API at: {}", sapiUrl);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<SystemApiPayload> request = new HttpEntity<>(payload, headers);

        try {
            ResponseEntity<String> response =
                    restTemplate.postForEntity(sapiUrl, request, String.class);
            log.info("System API response status: {}", response.getStatusCode());
            return response;
        } catch (Exception e) {
            log.error("Error calling System API: {}", e.getMessage());
            throw new RuntimeException("System API call failed: " + e.getMessage(), e);
        }
    }
}