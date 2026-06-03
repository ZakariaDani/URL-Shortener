package com.dani.urlshortener.domain.exception;


/**
 * @author zakariadani
 **/
public class ShortLinkNotFoundException extends AppException {
    public ShortLinkNotFoundException(String message) {
        super(message);
    }
}
