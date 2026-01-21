package com.otp.repo;

import com.otp.model.BlockEntry;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class BlockRepository {

    private final Map<String, BlockEntry> blockedUsers = new ConcurrentHashMap<>();

    public void save(BlockEntry entry) {
        blockedUsers.put(entry.getIdentifier(), entry);
    }

    public Optional<BlockEntry> find(String identifier) {
        return Optional.ofNullable(blockedUsers.get(identifier));
    }

    public void remove(String identifier) {
        blockedUsers.remove(identifier);
    }
}
