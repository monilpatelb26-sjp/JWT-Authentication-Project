package com.sjp.JWTSecurity.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    @Value("${jwt.sceret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private String jwtExpirationTime;
}
