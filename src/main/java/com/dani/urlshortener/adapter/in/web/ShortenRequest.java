package com.dani.urlshortener.adapter.in.web;

import java.time.Instant;

/**
 * @author zakariadani
 **/
public record ShortenRequest(
        String targetUrl,
        String code,
        Instant expiresAt,
        int maxHits
) {}
