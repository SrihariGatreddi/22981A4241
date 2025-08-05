package com.affordmed.urlshortener.controller;

import com.affordmed.urlshortener.model.ShortUrl;
import com.affordmed.urlshortener.service.UrlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
public class UrlController {

    private final UrlService urlService = new UrlService();

    @PostMapping("/shorturls")
    public ResponseEntity<?> createShortUrl(@RequestBody Map<String, Object> body) {
        try {
            String url = (String) body.get("url");
            Integer validity = body.get("validity") != null ? (Integer) body.get("validity") : null;
            String customShortcode = body.get("shortcode") != null ? (String) body.get("shortcode") : null;

            ShortUrl shortUrl = urlService.createShortUrl(url, validity, customShortcode);
            return new ResponseEntity<>(shortUrl, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{shortcode}")
    public ResponseEntity<?> redirect(@PathVariable String shortcode, HttpServletRequest request) {
        try {
            String referrer = request.getHeader("referer");
            String originalUrl = urlService.getRedirectUrl(shortcode, referrer);
            return ResponseEntity.status(HttpStatus.FOUND).header("Location", originalUrl).build();
        } catch (Exception e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/shorturls/{shortcode}")
    public ResponseEntity<?> getStatistics(@PathVariable String shortcode) {
        try {
            Map<String, Object> stats = urlService.getStatistics(shortcode);
            return new ResponseEntity<>(stats, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(Map.of("error", e.getMessage()), HttpStatus.NOT_FOUND);
        }
    }
}
