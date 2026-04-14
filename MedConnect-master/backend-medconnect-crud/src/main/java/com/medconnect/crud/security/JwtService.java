package com.medconnect.crud.security;

import com.medconnect.crud.domain.AppRole;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.List;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

  private final JwtProperties jwtProperties;

  public JwtService(JwtProperties jwtProperties) {
    this.jwtProperties = jwtProperties;
  }

  public String createAccessToken(
      Long userId,
      String email,
      AppRole primaryRole,
      List<String> permissions,
      String jti,
      String patientTokenId,
      String doctorTokenId,
      String secretaryTokenId,
      String managerTokenId) {
    Date now = new Date();
    Date exp = new Date(now.getTime() + jwtProperties.getExpirationMs());
    return Jwts.builder()
        .subject(String.valueOf(userId))
        .claim("email", email)
        .claim("role", primaryRole.jwtName())
        .claim("permissions", permissions)
        .claim("jti", jti)
        .claim("pid", patientTokenId)
        .claim("did", doctorTokenId)
        .claim("sid", secretaryTokenId)
        .claim("mid", managerTokenId)
        .issuedAt(now)
        .expiration(exp)
        .signWith(signingKey())
        .compact();
  }

  public Claims parseClaims(String token)
      throws ExpiredJwtException, MalformedJwtException, io.jsonwebtoken.security.SecurityException {
    return Jwts.parser()
        .verifyWith(signingKey())
        .build()
        .parseSignedClaims(token)
        .getPayload();
  }

  private SecretKey signingKey() {
    byte[] raw = jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8);
    try {
      MessageDigest md = MessageDigest.getInstance("SHA-256");
      byte[] digest = md.digest(raw);
      return Keys.hmacShaKeyFor(digest);
    } catch (NoSuchAlgorithmException e) {
      throw new IllegalStateException(e);
    }
  }
}
