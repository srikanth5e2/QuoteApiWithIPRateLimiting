package com.QuoteApi.Controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.QuoteApi.Service.QuoteService;

@RestController
public class QuoteController {
	private final QuoteService quoteService;
    public QuoteController(QuoteService quoteService) { this.quoteService = quoteService; }

    @GetMapping("/api/quote")
    public ResponseEntity<Map<String, String>> getQuote() {
        String quote = quoteService.getRandomQuote();
        return ResponseEntity.ok(Map.of("quote", quote));
    }

}
