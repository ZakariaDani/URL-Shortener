package com.dani.urlshortener.domain.exception;


/**
 * @author zakariadani
 **/
public class LinkExpiredException extends AppException {
    public LinkExpiredException(String message) {
        super(message);
    }
}
