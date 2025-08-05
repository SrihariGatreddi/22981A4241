package com.affordmed.urlshortener.model;

import java.time.Instant;

public class ClickData {
    private Instant timestamp;
    private String referrer;
    private String location;

    public ClickData() {}

    public ClickData(Instant timestamp, String referrer, String location) {
        this.timestamp = timestamp;
        this.referrer = referrer;
        this.location = location;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getReferrer() {
        return referrer;
    }

    public String getLocation() {
        return location;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public void setReferrer(String referrer) {
        this.referrer = referrer;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
