package com.dani.urlshortener.domain.exception;

public class DuplicateShortCodeException extends AppException {

    public DuplicateShortCodeException(String code) {
        super("Short code already exists: " + code);
    }
}
