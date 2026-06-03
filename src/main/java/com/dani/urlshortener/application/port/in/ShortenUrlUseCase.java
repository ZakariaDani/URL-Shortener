package com.dani.urlshortener.application.port.in;

import com.dani.urlshortener.domain.model.ShortCode;
import com.dani.urlshortener.domain.model.ShortLink;

import java.time.Instant;

/**
 * @author zakariadani
 **/
public interface ShortenUrlUseCase {
    ShortLink shorten(ShortenUrlCommand command);
}
