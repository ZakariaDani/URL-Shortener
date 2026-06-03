package com.dani.urlshortener.domain.exception;


/**
 * @author zakariadani
 **/
public class LinkLimitReachedException extends AppException {
    public LinkLimitReachedException(String message) {
        super(message);
    }
}
