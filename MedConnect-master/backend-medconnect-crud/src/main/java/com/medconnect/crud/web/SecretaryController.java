package com.medconnect.crud.web;

import com.medconnect.crud.domain.Secretary;
import com.medconnect.crud.service.SecretaryService;
import com.medconnect.crud.web.dto.SecretaryCreateRequest;
import com.medconnect.crud.web.dto.SecretaryResponse;
import com.medconnect.crud.web.dto.SecretaryUpdateRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/secretaries")
@PreAuthorize("hasRole('MANAGER')")
public class SecretaryController {

  private final SecretaryService secretaryService;

  public SecretaryController(SecretaryService secretaryService) {
    this.secretaryService = secretaryService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public SecretaryResponse create(@Valid @RequestBody SecretaryCreateRequest req) {
    Secretary s = secretaryService.create(req);
    return toResponse(s);
  }

  @GetMapping
  public List<SecretaryResponse> list() {
    return secretaryService.list().stream().map(this::toResponse).toList();
  }

  @GetMapping("/by-email/{email}")
  public SecretaryResponse getByEmail(@PathVariable String email) {
    return toResponse(secretaryService.getByEmail(email));
  }

  @PutMapping("/by-email/{email}")
  public SecretaryResponse updateByEmail(
      @PathVariable String email, @Valid @RequestBody SecretaryUpdateRequest req) {
    return toResponse(secretaryService.updateByEmail(email, req));
  }

  @DeleteMapping("/by-email/{email}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteByEmail(@PathVariable String email) {
    secretaryService.deleteByEmail(email);
  }

  private SecretaryResponse toResponse(Secretary s) {
    return new SecretaryResponse(s.getFullName(), s.getEmail(), s.getPhone(), s.getDepartment());
  }
}

