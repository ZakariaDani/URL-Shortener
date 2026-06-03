package com.dani.urlshortener.adapter.out.generator;

import com.dani.urlshortener.application.port.out.ShortCodeGenerator;
import com.dani.urlshortener.domain.model.ShortCode;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

/**
 * @author zakariadani
 **/
@Component
public class RandomShortCodeGenerator implements ShortCodeGenerator {

    private static final String CHARS =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int LENGTH = 6;
    private static final SecureRandom RANDOM = new SecureRandom();

    @Override
    public ShortCode generate() {
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = 0; i < LENGTH; i++) {
            sb.append(CHARS.charAt(RANDOM.nextInt(CHARS.length())));
        }
        return new ShortCode(sb.toString());
    }
}
