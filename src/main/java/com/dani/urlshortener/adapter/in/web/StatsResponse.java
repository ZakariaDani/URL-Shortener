package com.dani.urlshortener.adapter.in.web;

import java.time.Instant;

/**
 * @author zakariadani
 **/
public record StatsResponse(
        String code,
        String targetUrl,
        int maxHits,
        int remainingHits,
        Instant expiresAt,
        boolean expired,
        boolean limitReached
) {}
