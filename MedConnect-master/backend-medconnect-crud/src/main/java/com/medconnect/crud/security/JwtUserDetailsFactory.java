package com.medconnect.crud.security;

import com.medconnect.crud.domain.AppRole;
import io.jsonwebtoken.Claims;
import java.util.ArrayList;
import java.util.List;

public final class JwtUserDetailsFactory {

  private JwtUserDetailsFactory() {}

  @SuppressWarnings("unchecked")
  public static JwtUserDetails fromClaims(Claims claims) {
    Long userId = Long.parseLong(claims.getSubject());
    String email = claims.get("email", String.class);
    String roleStr = claims.get("role", String.class);
    AppRole primary = AppRole.fromJwtName(roleStr);
    Object permsObj = claims.get("permissions");
    List<String> permissions = new ArrayList<>();
    if (permsObj instanceof List<?> list) {
      for (Object o : list) {
        if (o != null) {
          permissions.add(o.toString());
        }
      }
    }
    String jti = claims.get("jti", String.class);
    return new JwtUserDetails(
        userId,
        email,
        "",
        true,
        primary,
        permissions,
        jti,
        claims.get("pid", String.class),
        claims.get("did", String.class),
        claims.get("sid", String.class),
        claims.get("mid", String.class));
  }
}
