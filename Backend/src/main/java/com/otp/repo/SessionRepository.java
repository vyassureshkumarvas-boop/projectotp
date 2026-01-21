package com.otp.repo;

import com.otp.model.SessionEntry;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class SessionRepository {

    private final Map<String, SessionEntry> sessions = new ConcurrentHashMap<>();

    public void save(SessionEntry session) {
        sessions.put(session.getToken(), session);
    }

    public Optional<SessionEntry> findByToken(String token) {
        return Optional.ofNullable(sessions.get(token));
    }
}
