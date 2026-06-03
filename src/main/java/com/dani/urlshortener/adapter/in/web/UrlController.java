package com.dani.urlshortener.adapter.in.web;

import com.dani.urlshortener.application.port.in.GetStatsUseCase;
import com.dani.urlshortener.application.port.in.ResolveUrlUseCase;
import com.dani.urlshortener.application.port.in.ShortenUrlCommand;
import com.dani.urlshortener.application.port.in.ShortenUrlUseCase;
import com.dani.urlshortener.domain.model.ShortCode;
import com.dani.urlshortener.domain.model.ShortLink;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

/**
 * @author zakariadani
 **/
@RestController
@RequestMapping("/api")
public class UrlController {

    private final ShortenUrlUseCase shortenUrlUseCase;
    private final ResolveUrlUseCase resolveUrlUseCase;
    private final GetStatsUseCase getStatsUseCase;

    public UrlController(ShortenUrlUseCase shortenUrlUseCase,
                         ResolveUrlUseCase resolveUrlUseCase,
                         GetStatsUseCase getStatsUseCase) {
        this.shortenUrlUseCase = shortenUrlUseCase;
        this.resolveUrlUseCase = resolveUrlUseCase;
        this.getStatsUseCase   = getStatsUseCase;
    }

    @PostMapping("/shorten")
    public ResponseEntity<ShortenResponse> shorten(@RequestBody ShortenRequest request) {
        ShortenUrlCommand command = new ShortenUrlCommand(
                request.targetUrl(),
                request.code() != null ? new ShortCode(request.code()) : null,
                request.expiresAt(),
                request.maxHits()
        );
        ShortLink link = shortenUrlUseCase.shorten(command);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ShortenResponse(link.getCode().value(), link.getTargetUrl()));
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> resolve(@PathVariable String code) {
        String targetUrl = resolveUrlUseCase.resolve(new ShortCode(code));
        return ResponseEntity
                .status(HttpStatus.FOUND)
                .location(URI.create(targetUrl))
                .build();
    }

    @GetMapping("/{code}/stats")
    public ResponseEntity<StatsResponse> stats(@PathVariable String code) {
        ShortLink link = getStatsUseCase.getStats(new ShortCode(code));
        return ResponseEntity.ok(new StatsResponse(
                link.getCode().value(),
                link.getTargetUrl(),
                link.getMaxHits(),
                link.getRemainingHits(),
                link.getExpiresAt(),
                link.isExpired(),
                link.hasReachedLimit()
        ));
    }
}
