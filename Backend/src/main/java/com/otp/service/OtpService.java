package com.otp.service;

import com.otp.model.BlockEntry;
import com.otp.model.OtpEntry;
import com.otp.repo.BlockRepository;
import com.otp.repo.OtpRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class OtpService {

    private static final int OTP_EXPIRY_MINUTES = 5;
    private static final int MAX_ATTEMPTS = 3;
    private static final int BLOCK_MINUTES = 10;

    private final OtpRepository otpRepository;
    private final BlockRepository blockRepository;

    public OtpService(OtpRepository otpRepository, BlockRepository blockRepository) {
        this.otpRepository = otpRepository;
        this.blockRepository = blockRepository;
    }

    public void generateOtp(String identifier) {

        blockRepository.find(identifier).ifPresent(block -> {
            if (block.getBlockedUntil().isAfter(LocalDateTime.now())) {
                throw new RuntimeException("Identifier is blocked");
            }
        });

        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        OtpEntry entry = new OtpEntry(
                identifier,
                otp,
                LocalDateTime.now().plusMinutes(OTP_EXPIRY_MINUTES),
                0
        );

        otpRepository.save(entry);

        // Mock OTP delivery
        System.out.println("OTP for " + identifier + " : " + otp);
    }

    public void validateOtp(String identifier, String otp) {

        OtpEntry entry = otpRepository.findByIdentifier(identifier)
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (entry.getExpiryTime().isBefore(LocalDateTime.now())) {
            otpRepository.delete(identifier);
            throw new RuntimeException("OTP expired");
        }

        if (!entry.getOtp().equals(otp)) {
            entry.setAttempts(entry.getAttempts() + 1);
            otpRepository.save(entry);

            if (entry.getAttempts() >= MAX_ATTEMPTS) {
                blockRepository.save(new BlockEntry(
                        identifier,
                        LocalDateTime.now().plusMinutes(BLOCK_MINUTES)
                ));
                otpRepository.delete(identifier);
            }

            throw new RuntimeException("Invalid OTP");
        }

        otpRepository.delete(identifier);
    }
}
