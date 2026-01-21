package com.otp.dto;

import lombok.Data;

@Data
public class OtpVerifyRequest {

    private String identifier;
    private String otp;
}
