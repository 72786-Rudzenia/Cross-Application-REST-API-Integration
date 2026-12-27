package com.marketplace.service;

import com.marketplace.model.Product;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@Service
public class ExternalProductService {

    private final RestClient restClient;
    private final String baseUrl;
    private final String productsPath;

    public ExternalProductService(
            @Value("${partner.api.base-url}") String baseUrl,
            @Value("${partner.api.products-path:/api/products}") String productsPath) {
        this.baseUrl = baseUrl.replaceAll("/+$", "");
        this.productsPath = productsPath.startsWith("/") ? productsPath : "/" + productsPath;

        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(3));
        factory.setReadTimeout(Duration.ofSeconds(5));

        this.restClient = RestClient.builder()
                .requestFactory(factory)
                .build();
    }

    public Map<String, Object> fetchPartnerProducts() {
        try {
            List<Product> items = restClient.get()
                    .uri(baseUrl + productsPath)
                    .retrieve()
                    .body(new ParameterizedTypeReference<>() {});

            List<Product> safeItems = items != null ? items : List.of();
            return Map.of(
                    "source", "partner",
                    "available", true,
                    "items", safeItems,
                    "message", "External products loaded successfully."
            );
        } catch (Exception ex) {
            return Map.of(
                    "source", "partner",
                    "available", false,
                    "items", List.of(),
                    "message", "External supplier API is temporarily unavailable: " + ex.getClass().getSimpleName()
            );
        }
    }
}