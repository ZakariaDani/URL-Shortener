package com.dani.urlshortener.application.port.out;

import com.dani.urlshortener.domain.model.ShortCode;

/**
 * @author zakariadani
 **/
public interface ShortCodeGenerator {
    ShortCode generate();
}
