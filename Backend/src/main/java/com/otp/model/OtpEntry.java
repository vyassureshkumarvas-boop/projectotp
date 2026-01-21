package com.otp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtpEntry {

    private String identifier;        // email or phone
    private String otp;
    private LocalDateTime expiryTime;
    private int attempts;
}
