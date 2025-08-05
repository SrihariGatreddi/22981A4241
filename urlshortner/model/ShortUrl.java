package com.affordmed.urlshortener.model;

import java.util.ArrayList;
import java.util.List;

public class ShortUrl {
    private String originalUrl;
    private String shortCode;
    private long createdAt;
    private long expiryTimeInMillis;
    private List<ClickData> clicks = new ArrayList<>();

    public ShortUrl() {}

    public ShortUrl(String originalUrl, String shortCode, long expiryTimeInMillis) {
        this.originalUrl = originalUrl;
        this.shortCode = shortCode;
        this.createdAt = System.currentTimeMillis();
        this.expiryTimeInMillis = expiryTimeInMillis;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public long getExpiryTimeInMillis() {
        return expiryTimeInMillis;
    }

    public List<ClickData> getClicks() {
        return clicks;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public void setShortCode(String shortCode) {
        this.shortCode = shortCode;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public void setExpiryTimeInMillis(long expiryTimeInMillis) {
        this.expiryTimeInMillis = expiryTimeInMillis;
    }

    public void setClicks(List<ClickData> clicks) {
        this.clicks = clicks;
    }

    public void addClick(ClickData click) {
        this.clicks.add(click);
    }
}
