package com.example.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RagController {

    private final PenpotDesignService penpotDesignService;

    public RagController(PenpotDesignService penpotDesignService) {
        this.penpotDesignService = penpotDesignService;
    }

    @PostMapping("/generate-design")
    public String generateDesign(@RequestBody MessageRequest request) {
        return penpotDesignService.generateDesignCode(request.message());
    }

    /**
     * Data Transfer Object (DTO) for the request body.
     * Automatically deserializes JSON like: {"message": "I want to generate..."}
     */
    public static record MessageRequest(String message) {
        // This is a Java record - it automatically provides:
        // - Constructor: MessageRequest(String message)
        // - Getter: message() method
        // - equals(), hashCode(), toString() methods
    }
}