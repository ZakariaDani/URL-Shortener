package com.dani.urlshortener.application.service;

import com.dani.urlshortener.application.port.in.ShortenUrlCommand;
import com.dani.urlshortener.application.port.in.ShortenUrlUseCase;
import com.dani.urlshortener.application.port.out.ShortCodeGenerator;
import com.dani.urlshortener.application.port.out.ShortLinkRepository;
import com.dani.urlshortener.domain.model.ShortCode;
import com.dani.urlshortener.domain.model.ShortLink;

/**
 * @author zakariadani
 **/
public class ShortenUrlService implements ShortenUrlUseCase {

    private final ShortLinkRepository repository;
    private final ShortCodeGenerator generator;

    public ShortenUrlService(ShortLinkRepository repository, ShortCodeGenerator generator) {
        this.repository = repository;
        this.generator = generator;
    }


    @Override
    public ShortLink shorten(ShortenUrlCommand command) {
        ShortCode code = command.code() != null
                ? command.code()
                : generator.generate();

        ShortLink link = new ShortLink(code, command.targetUrl(),
                command.expiresAt(), command.maxHits());

        return repository.save(link);
    }
}
