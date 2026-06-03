package com.dani.urlshortener.application.service;

import com.dani.urlshortener.application.port.in.ResolveUrlUseCase;
import com.dani.urlshortener.application.port.out.ShortLinkRepository;
import com.dani.urlshortener.domain.exception.ShortLinkNotFoundException;
import com.dani.urlshortener.domain.model.ShortCode;
import com.dani.urlshortener.domain.model.ShortLink;

/**
 * @author zakariadani
 **/
public class ResolveUrlService implements ResolveUrlUseCase {

    private final ShortLinkRepository repository;

    public ResolveUrlService(ShortLinkRepository repository) {
        this.repository = repository;
    }

    @Override
    public String resolve(ShortCode code) {
        ShortLink link = repository.findByCode(code)
                .orElseThrow(() -> new ShortLinkNotFoundException(code.value()));
        link.recordHit();
        repository.save(link);
        return link.getTargetUrl();
    }

}
