package com.medconnect.crud.web;

import com.medconnect.crud.domain.Patient;
import com.medconnect.crud.service.PatientService;
import com.medconnect.crud.web.dto.PatientCreateRequest;
import com.medconnect.crud.web.dto.PatientResponse;
import com.medconnect.crud.web.dto.PatientUpdateRequest;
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
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

  private final PatientService patientService;

  public PatientController(PatientService patientService) {
    this.patientService = patientService;
  }

  @PostMapping
  @PreAuthorize("hasAnyRole('SECRETARY','MANAGER')")
  @org.springframework.web.bind.annotation.ResponseStatus(HttpStatus.CREATED)
  public PatientResponse create(@Valid @RequestBody PatientCreateRequest req) {
    Patient p = patientService.create(req);
    return toResponse(p);
  }

  @GetMapping
  @PreAuthorize("hasAnyRole('SECRETARY','MANAGER')")
  public List<PatientResponse> list() {
    return patientService.list().stream().map(this::toResponse).toList();
  }

  @GetMapping("/by-email/{email}")
  @PreAuthorize(
      "hasAnyRole('SECRETARY','MANAGER') or (hasRole('PATIENT') and @authz.isOwnEmail(#email))")
  public PatientResponse getByEmail(@PathVariable String email) {
    return toResponse(patientService.getByEmail(email));
  }

  @PutMapping("/by-email/{email}")
  @PreAuthorize(
      "hasAnyRole('SECRETARY','MANAGER') or (hasRole('PATIENT') and @authz.isOwnEmail(#email))")
  public PatientResponse updateByEmail(
      @PathVariable String email, @Valid @RequestBody PatientUpdateRequest req) {
    return toResponse(patientService.updateByEmail(email, req));
  }

  @DeleteMapping("/by-email/{email}")
  @PreAuthorize("hasRole('MANAGER')")
  @org.springframework.web.bind.annotation.ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteByEmail(@PathVariable String email) {
    patientService.deleteByEmail(email);
  }

  private PatientResponse toResponse(Patient p) {
    return new PatientResponse(p.getFullName(), p.getEmail(), p.getPhone(), p.getBirthDate());
  }
}

