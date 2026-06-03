package com.dani.urlshortener.application.port.in;

import com.dani.urlshortener.domain.model.ShortCode;

import java.time.Instant;

/**
    @author zakariadani
**/
public record ShortenUrlCommand(String targetUrl, ShortCode code, Instant expiresAt, int maxHits) {}

