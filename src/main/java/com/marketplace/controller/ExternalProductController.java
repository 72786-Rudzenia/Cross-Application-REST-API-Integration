package com.marketplace.controller;

import com.marketplace.service.ExternalProductService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/external")
@CrossOrigin(origins = "*")
public class ExternalProductController {

    private final ExternalProductService service;

    public ExternalProductController(ExternalProductService service) {
        this.service = service;
    }

    @GetMapping("/products")
    public Map<String, Object> products() {
        return service.fetchPartnerProducts();
    }
}