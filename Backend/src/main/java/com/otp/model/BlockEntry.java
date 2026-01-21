package com.otp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlockEntry {

    private String identifier;
    private LocalDateTime blockedUntil;
}
