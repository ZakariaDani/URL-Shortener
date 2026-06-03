package com.dani.urlshortener.application.service;

import com.dani.urlshortener.application.port.in.GetStatsUseCase;
import com.dani.urlshortener.application.port.out.ShortLinkRepository;
import com.dani.urlshortener.domain.exception.ShortLinkNotFoundException;
import com.dani.urlshortener.domain.model.ShortCode;
import com.dani.urlshortener.domain.model.ShortLink;

/**
 * @author zakariadani
 **/
public class GetStatsService implements GetStatsUseCase {

    private final ShortLinkRepository shortLinkRepository;

    public GetStatsService(ShortLinkRepository shortLinkRepository) {
        this.shortLinkRepository = shortLinkRepository;
    }

    @Override
    public ShortLink getStats(ShortCode code) {
        return shortLinkRepository.findByCode(code).orElseThrow(
                () -> new ShortLinkNotFoundException(code.value())
        );
    }
}
