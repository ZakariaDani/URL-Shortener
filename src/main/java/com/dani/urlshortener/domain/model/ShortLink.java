package com.dani.urlshortener.domain.model;

import com.dani.urlshortener.domain.exception.LinkExpiredException;
import com.dani.urlshortener.domain.exception.LinkLimitReachedException;

import java.time.Instant;

/**
 * @author zakariadani
 **/
public class ShortLink {

    private final ShortCode code;
    private final String targetUrl;
    private final Instant expiresAt;
    private final int maxHits;
    private int remainingHits;

    public ShortLink(ShortCode code, String targetUrl, Instant expiresAt, int maxHits) {
        validate(targetUrl, maxHits);
        this.code = code;
        this.targetUrl = targetUrl;
        this.expiresAt = expiresAt;
        this.maxHits = maxHits;
        this.remainingHits = maxHits;
    }

    private static void validate(String targetUrl, int maxHits) {
        if (targetUrl == null || targetUrl.isBlank())
            throw new IllegalArgumentException("Target URL must not be blank");
        if (maxHits < 0)
            throw new IllegalArgumentException("maxHits must be >= 0");
    }

    public ShortLink(ShortCode code, String targetUrl, Instant expiresAt, int maxHits, int remainingHits) {
        validate(targetUrl, maxHits);
        this.code = code;
        this.targetUrl = targetUrl;
        this.expiresAt = expiresAt;
        this.maxHits = maxHits;
        this.remainingHits = remainingHits;
    }

    public void recordHit() {
        if (isExpired()) throw new LinkExpiredException(code.value());
        if (maxHits > 0 && remainingHits == 0) throw new LinkLimitReachedException(code.value());
        if (maxHits > 0) remainingHits--;
    }

    public boolean isExpired() {
        return expiresAt != null && Instant.now().isAfter(expiresAt);
    }

    public boolean hasReachedLimit() {
        return maxHits > 0 && remainingHits == 0;
    }

    public boolean canBeAccessed() {
        return !isExpired() && !hasReachedLimit();
    }

    public ShortCode getCode()         { return code; }
    public String getTargetUrl()       { return targetUrl; }
    public Instant getExpiresAt()      { return expiresAt; }
    public int getMaxHits()            { return maxHits; }
    public int getRemainingHits()      { return remainingHits; }
}
