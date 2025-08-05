package com.affordmed.urlshortener.service;

import com.affordmed.urlshortener.model.ClickData;
import com.affordmed.urlshortener.model.ShortUrl;
import com.affordmed.urlshortener.repository.UrlRepository;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class UrlService {

    private static final int DEFAULT_VALIDITY_MINUTES = 30;

    public ShortUrl createShortUrl(String url, Integer validity, String customShortcode) throws Exception {
        if (url == null || !url.matches("^(http|https)://.*$")) {
            throw new IllegalArgumentException("Invalid or missing URL.");
        }

        int validityMinutes = (validity == null) ? DEFAULT_VALIDITY_MINUTES : validity;
        long expiry = System.currentTimeMillis() + validityMinutes * 60_000L;

        String shortCode;
        if (customShortcode != null && !customShortcode.isEmpty()) {
            if (!customShortcode.matches("^[a-zA-Z0-9_-]{4,20}$")) {
                throw new IllegalArgumentException("Shortcode must be alphanumeric and 4-20 characters.");
            }

            if (UrlRepository.exists(customShortcode)) {
                throw new Exception("Shortcode already exists.");
            }

            shortCode = customShortcode;
        } else {
            do {
                shortCode = generateRandomShortCode();
            } while (UrlRepository.exists(shortCode));
        }

        ShortUrl shortUrl = new ShortUrl(url, shortCode, expiry);
        UrlRepository.save(shortCode, shortUrl);
        return shortUrl;
    }

    public String getRedirectUrl(String shortcode, String referrer) throws Exception {
        ShortUrl shortUrl = UrlRepository.find(shortcode);
        if (shortUrl == null) {
            throw new Exception("Shortcode not found");
        }

        if (System.currentTimeMillis() > shortUrl.getExpiryTimeInMillis()) {
            throw new Exception("Shortlink expired");
        }

        ClickData click = new ClickData(Instant.now(), referrer, "India");
        shortUrl.addClick(click);

        return shortUrl.getOriginalUrl();
    }

    public Map<String, Object> getStatistics(String shortcode) throws Exception {
        ShortUrl shortUrl = UrlRepository.find(shortcode);
        if (shortUrl == null) {
            throw new Exception("Shortcode not found");
        }

        Map<String, Object> result = new HashMap<>();
        result.put("originalUrl", shortUrl.getOriginalUrl());
        result.put("shortcode", shortUrl.getShortCode());
        result.put("createdAt", format(shortUrl.getCreatedAt()));
        result.put("expiryAt", format(shortUrl.getExpiryTimeInMillis()));
        result.put("clickCount", shortUrl.getClicks().size());

        List<Map<String, Object>> clicks = new ArrayList<>();
        for (ClickData click : shortUrl.getClicks()) {
            Map<String, Object> c = new HashMap<>();
            c.put("timestamp", click.getTimestamp().toString());
            c.put("referrer", click.getReferrer());
            c.put("location", click.getLocation());
            clicks.add(c);
        }

        result.put("clicks", clicks);
        return result;
    }

    private String generateRandomShortCode() {
        return UUID.randomUUID().toString().substring(0, 6);
    }

    private String format(long millis) {
        return Instant.ofEpochMilli(millis).atOffset(ZoneOffset.UTC).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }
}
