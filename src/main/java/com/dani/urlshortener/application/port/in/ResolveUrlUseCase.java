package com.dani.urlshortener.application.port.in;

import com.dani.urlshortener.domain.model.ShortCode;

/**
 * @author zakariadani
 **/
public interface ResolveUrlUseCase {
    String resolve(ShortCode code);
}
