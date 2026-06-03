package com.dani.urlshortener.adapter.config;

import com.dani.urlshortener.application.port.in.GetStatsUseCase;
import com.dani.urlshortener.application.port.in.ResolveUrlUseCase;
import com.dani.urlshortener.application.port.in.ShortenUrlUseCase;
import com.dani.urlshortener.application.port.out.ShortCodeGenerator;
import com.dani.urlshortener.application.port.out.ShortLinkRepository;
import com.dani.urlshortener.application.service.GetStatsService;
import com.dani.urlshortener.application.service.ResolveUrlService;
import com.dani.urlshortener.application.service.ShortenUrlService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author zakariadani
 **/
@Configuration
public class ApplicationConfig {

    @Bean
    public ShortenUrlUseCase shortenUrlUseCase(ShortLinkRepository repository,
                                               ShortCodeGenerator generator) {
        return new ShortenUrlService(repository, generator);
    }

    @Bean
    public ResolveUrlUseCase resolveUrlUseCase(ShortLinkRepository repository) {
        return new ResolveUrlService(repository);
    }

    @Bean
    public GetStatsUseCase getStatsUseCase(ShortLinkRepository repository) {
        return new GetStatsService(repository);
    }
}
