package com.otp.service;

import com.otp.model.SessionEntry;
import com.otp.repo.SessionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class TokenService {

    private final SessionRepository sessionRepository;

    public TokenService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }

    public String generateToken(String identifier) {

        String token = UUID.randomUUID().toString();

        SessionEntry session = new SessionEntry(
                token,
                identifier,
                LocalDateTime.now()
        );

        sessionRepository.save(session);
        return token;
    }

    public SessionEntry validateToken(String token) {
        return sessionRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid token"));
    }
}
