package com.dani.urlshortener.domain.exception;


/**
 * @author zakariadani
 **/
public class AppException extends RuntimeException {

    public AppException(String message) {
        super(message);
    }

}
