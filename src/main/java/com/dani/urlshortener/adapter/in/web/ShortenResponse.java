package com.dani.urlshortener.adapter.in.web;

/**
 * @author zakariadani
 **/
public record ShortenResponse(
        String code,
        String targetUrl
) {}
