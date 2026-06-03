package com.dani.urlshortener.adapter.out.persistence;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

/**
 * @author zakariadani
 **/

@Entity
@Table(name = "short_links")
@Getter
@Setter
public class ShortLinkJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String targetUrl;

    private Instant expiresAt;

    @Column(nullable = false)
    private int maxHits;

    @Column(nullable = false)
    private int remainingHits;

    @Column(nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected ShortLinkJpaEntity() {}
}
