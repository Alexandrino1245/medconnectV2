package com.medconnect.crud.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medconnect.crud.service.SessionService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

  private final JwtService jwtService;
  private final SessionService sessionService;
  private final ObjectMapper objectMapper = new ObjectMapper();

  public JwtAuthenticationFilter(JwtService jwtService, SessionService sessionService) {
    this.jwtService = jwtService;
    this.sessionService = sessionService;
  }

  @Override
  protected void doFilterInternal(
      @NonNull HttpServletRequest request,
      @NonNull HttpServletResponse response,
      @NonNull FilterChain filterChain)
      throws ServletException, IOException {
    String path = request.getRequestURI();
    if (path.startsWith("/api/auth/login")) {
      filterChain.doFilter(request, response);
      return;
    }
    if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
      filterChain.doFilter(request, response);
      return;
    }
    String header = request.getHeader(HttpHeaders.AUTHORIZATION);
    if (header == null || !header.startsWith("Bearer ")) {
      filterChain.doFilter(request, response);
      return;
    }
    String token = header.substring(7).trim();
    try {
      Claims claims = jwtService.parseClaims(token);
      String jti = claims.get("jti", String.class);
      if (jti == null || !sessionService.isSessionActive(jti)) {
        writeUnauthorized(response, "Sessão expirada. Faça login novamente.");
        return;
      }
      JwtUserDetails principal = JwtUserDetailsFactory.fromClaims(claims);
      UsernamePasswordAuthenticationToken auth =
          new UsernamePasswordAuthenticationToken(
              principal, null, principal.getAuthorities());
      SecurityContextHolder.getContext().setAuthentication(auth);
    } catch (ExpiredJwtException e) {
      writeUnauthorized(response, "Sessão expirada. Faça login novamente.");
      return;
    } catch (MalformedJwtException | io.jsonwebtoken.security.SecurityException e) {
      writeUnauthorized(response, "Sessão expirada. Faça login novamente.");
      return;
    } catch (Exception e) {
      writeUnauthorized(response, "Sessão expirada. Faça login novamente.");
      return;
    }
    filterChain.doFilter(request, response);
  }

  private void writeUnauthorized(HttpServletResponse response, String message) throws IOException {
    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    response.setContentType(MediaType.APPLICATION_JSON_VALUE);
    response.setCharacterEncoding("UTF-8");
    Map<String, String> body = new HashMap<>();
    body.put("message", message);
    response.getWriter().write(objectMapper.writeValueAsString(body));
  }
}
