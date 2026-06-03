package com.dani.urlshortener.adapter.out.persistence;

import com.dani.urlshortener.application.port.out.ShortLinkRepository;
import com.dani.urlshortener.domain.exception.DuplicateShortCodeException;
import com.dani.urlshortener.domain.model.ShortCode;
import com.dani.urlshortener.domain.model.ShortLink;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * @author zakariadani
 **/
@Component
public class ShortLinkPersistenceAdapter implements ShortLinkRepository {

    private final ShortLinkJpaRepository shortLinkJpaRepository;

    public ShortLinkPersistenceAdapter(ShortLinkJpaRepository shortLinkJpaRepository) {
        this.shortLinkJpaRepository = shortLinkJpaRepository;
    }

    @Override
    public Optional<ShortLink> findByCode(ShortCode code) {
        return shortLinkJpaRepository.findByCode(code.value())
                .map(this::toDomain);
    }

    @Override
    public ShortLink save(ShortLink link) {
        ShortLinkJpaEntity entity = shortLinkJpaRepository.findByCode(link.getCode().value())
                .map(existing -> updateEntity(existing, link))
                .orElseGet(() -> toEntity(link));
        try {
            return toDomain(shortLinkJpaRepository.save(entity));
        } catch (DataIntegrityViolationException ex) {
            throw new DuplicateShortCodeException(link.getCode().value());
        }
    }

    private ShortLinkJpaEntity updateEntity(ShortLinkJpaEntity entity, ShortLink link) {
        entity.setTargetUrl(link.getTargetUrl());
        entity.setExpiresAt(link.getExpiresAt());
        entity.setMaxHits(link.getMaxHits());
        entity.setRemainingHits(link.getRemainingHits());
        return entity;
    }

    private ShortLink toDomain(ShortLinkJpaEntity entity) {
        return new ShortLink(
                new ShortCode(entity.getCode()),
                entity.getTargetUrl(),
                entity.getExpiresAt(),
                entity.getMaxHits(),
                entity.getRemainingHits()
        );
    }

    private ShortLinkJpaEntity toEntity(ShortLink link) {
        ShortLinkJpaEntity entity = new ShortLinkJpaEntity();
        entity.setCode(link.getCode().value());
        entity.setTargetUrl(link.getTargetUrl());
        entity.setExpiresAt(link.getExpiresAt());
        entity.setMaxHits(link.getMaxHits());
        entity.setRemainingHits(link.getRemainingHits());
        return entity;
    }
}
