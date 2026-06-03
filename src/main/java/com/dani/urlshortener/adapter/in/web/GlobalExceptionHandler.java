package com.dani.urlshortener.adapter.in.web;

import com.dani.urlshortener.domain.exception.DuplicateShortCodeException;
import com.dani.urlshortener.domain.exception.LinkExpiredException;
import com.dani.urlshortener.domain.exception.LinkLimitReachedException;
import com.dani.urlshortener.domain.exception.ShortLinkNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * @author zakariadani
 **/
@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(DuplicateShortCodeException.class)
    public ResponseEntity<String> handleConflict(DuplicateShortCodeException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(ShortLinkNotFoundException.class)
    public ResponseEntity<String> handleNotFound(ShortLinkNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler({ LinkExpiredException.class, LinkLimitReachedException.class })
    public ResponseEntity<String> handleGone(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.GONE).body(ex.getMessage());
    }

}
