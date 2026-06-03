package com.dani.urlshortener.application.port.out;

import com.dani.urlshortener.domain.model.ShortCode;
import com.dani.urlshortener.domain.model.ShortLink;

import java.util.Optional;

/**
 * @author zakariadani
 **/
public interface ShortLinkRepository {
    Optional<ShortLink> findByCode(ShortCode code);

    ShortLink save(ShortLink link);
}
