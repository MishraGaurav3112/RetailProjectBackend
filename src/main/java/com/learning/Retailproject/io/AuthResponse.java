package com.learning.Retailproject.io;

import lombok.AllArgsConstructor;
import lombok.Getter;
import software.amazon.awssdk.services.s3.endpoints.internal.Value;


@Getter
@AllArgsConstructor
public class AuthResponse {

    private String email;
    private String role;
    private String token;

}
