package com.otp.repo;

import com.otp.model.OtpEntry;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class OtpRepository {

    private final Map<String, OtpEntry> otpStore = new ConcurrentHashMap<>();

    public void save(OtpEntry entry) {
        otpStore.put(entry.getIdentifier(), entry);
    }

    public Optional<OtpEntry> findByIdentifier(String identifier) {
        return Optional.ofNullable(otpStore.get(identifier));
    }

    public void delete(String identifier) {
        otpStore.remove(identifier);
    }
}
