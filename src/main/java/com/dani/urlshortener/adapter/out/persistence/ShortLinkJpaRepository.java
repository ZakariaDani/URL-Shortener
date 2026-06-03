package com.dani.urlshortener.adapter.out.persistence;

import com.dani.urlshortener.domain.model.ShortLink;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * @author zakariadani
 **/
public interface ShortLinkJpaRepository extends JpaRepository<ShortLinkJpaEntity, Long> {

    Optional<ShortLinkJpaEntity> findByCode(String code);
}
