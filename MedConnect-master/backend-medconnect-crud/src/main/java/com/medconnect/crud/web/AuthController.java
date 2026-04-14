package com.medconnect.crud.web;

import com.medconnect.crud.security.JwtUserDetails;
import com.medconnect.crud.service.AuthService;
import com.medconnect.crud.web.dto.AuthLoginRequest;
import com.medconnect.crud.web.dto.AuthLoginResponse;
import com.medconnect.crud.web.dto.ChangePasswordRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final AuthService authService;

  public AuthController(AuthService authService) {
    this.authService = authService;
  }

  @PostMapping("/login")
  public AuthLoginResponse login(@Valid @RequestBody AuthLoginRequest req) {
    return authService.login(req);
  }

  @PostMapping("/logout")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void logout(@AuthenticationPrincipal JwtUserDetails user) {
    authService.logout(user.getJti());
  }

  @PostMapping("/change-password")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void changePassword(
      @AuthenticationPrincipal JwtUserDetails user,
      @Valid @RequestBody ChangePasswordRequest req) {
    authService.changePassword(user.getUserId(), req);
  }
}
