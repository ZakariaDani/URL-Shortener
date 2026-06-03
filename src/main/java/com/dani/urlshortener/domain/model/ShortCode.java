package com.dani.urlshortener.domain.model;

import java.util.Set;
import java.util.regex.Pattern;

/**
 * @author zakariadani
 **/
public record ShortCode(String value) {

    private static final Pattern VALID = Pattern.compile("^[a-zA-Z0-9]{4,16}$");
    private static final Set<String> RESERVED = Set.of("api", "admin", "health");

    public ShortCode {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException("Short code must not be blank");
        if (!VALID.matcher(value).matches())
            throw new IllegalArgumentException("Short code must be 4-16 alphanumeric chars");
        if (RESERVED.contains(value.toLowerCase()))
            throw new IllegalArgumentException("Short code is reserved");
    }
}
