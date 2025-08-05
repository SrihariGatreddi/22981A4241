package com.affordmed.urlshortener.repository;

import com.affordmed.urlshortener.model.ShortUrl;

import java.util.concurrent.ConcurrentHashMap;

public class UrlRepository {
    private static final ConcurrentHashMap<String, ShortUrl> urlMap = new ConcurrentHashMap<>();

    public static void save(String shortCode, ShortUrl shortUrl) {
        urlMap.put(shortCode, shortUrl);
    }

    public static ShortUrl find(String shortCode) {
        return urlMap.get(shortCode);
    }

    public static boolean exists(String shortCode) {
        return urlMap.containsKey(shortCode);
    }

    public static void clear() {
        urlMap.clear();
    }
}
