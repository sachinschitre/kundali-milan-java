package com.kundalimilan.kundalimilan.controller;

import com.kundalimilan.kundalimilan.dto.KundaliMilanRequest;
import com.kundalimilan.kundalimilan.dto.KundaliMilanResponse;
import com.kundalimilan.kundalimilan.service.OllamaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for handling Kundali Milan requests
 */
@Controller
public class KundaliMilanController {
    
    private final OllamaService ollamaService;
    
    @Autowired
    public KundaliMilanController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }
    
    /**
     * Serve the main page
     */
    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }
    
    /**
     * Handle Kundali Milan matching request
     */
    @PostMapping("/match")
    @ResponseBody
    public ResponseEntity<KundaliMilanResponse> match(@Valid @RequestBody KundaliMilanRequest request) {
        try {
            String result = ollamaService.generateKundaliMilanReport(request.getGroom(), request.getBride())
                    .block(); // Convert Mono to blocking call for simplicity
            
            return ResponseEntity.ok(new KundaliMilanResponse(result));
        } catch (Exception e) {
            String errorMessage = e.getMessage();
            String hint = "Please ensure Ollama is running and the model is available";
            
            if (errorMessage.contains("Hint:")) {
                String[] parts = errorMessage.split("Hint:");
                errorMessage = parts[0].trim();
                hint = parts[1].trim();
            }
            
            return ResponseEntity.status(500)
                    .body(new KundaliMilanResponse(errorMessage, hint));
        }
    }
}

