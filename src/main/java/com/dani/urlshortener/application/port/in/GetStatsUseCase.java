package com.dani.urlshortener.application.port.in;

import com.dani.urlshortener.domain.model.ShortCode;
import com.dani.urlshortener.domain.model.ShortLink;

/**
 * @author zakariadani
 **/
public interface GetStatsUseCase {
    ShortLink getStats(ShortCode code);
}
