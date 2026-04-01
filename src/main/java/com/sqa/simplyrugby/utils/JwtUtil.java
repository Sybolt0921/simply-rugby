package com.sqa.simplyrugby.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SecureDigestAlgorithm;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

public class JwtUtil {

    private static final String SECRET_KEY = "secrelkkkkjjjjjjjjjjdsnabdiashdashduhaist";
    private static final long EXPIRATION_TIME = 1000L * 60 * 60 * 24 * 7;

    public static String createJwt(Map<String, Object> claims) {
        SecureDigestAlgorithm<SecretKey, SecretKey> algorithm = Jwts.SIG.HS256;
        long expMillis = System.currentTimeMillis() + EXPIRATION_TIME;
        Date exp = new Date(expMillis);
        SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .claims(claims)
                .expiration(exp)
                .signWith(key, algorithm)
                .compact();
    }

    public static Jws<Claims> parseJwt(String token) {
        SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token);
    }

    public static Long getUserIdFromToken(String token) {
        Jws<Claims> jws = parseJwt(token);
        return Long.valueOf(jws.getPayload().get("userId").toString());
    }
}