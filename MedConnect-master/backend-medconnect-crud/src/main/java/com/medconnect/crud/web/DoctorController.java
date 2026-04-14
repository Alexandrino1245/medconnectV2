package com.medconnect.crud.web;

import com.medconnect.crud.domain.Doctor;
import com.medconnect.crud.service.DoctorService;
import com.medconnect.crud.web.dto.DoctorCreateRequest;
import com.medconnect.crud.web.dto.DoctorResponse;
import com.medconnect.crud.web.dto.DoctorUpdateRequest;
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
@RequestMapping("/api/doctors")
public class DoctorController {

  private final DoctorService doctorService;

  public DoctorController(DoctorService doctorService) {
    this.doctorService = doctorService;
  }

  @PostMapping
  @PreAuthorize("hasRole('MANAGER')")
  @ResponseStatus(HttpStatus.CREATED)
  public DoctorResponse create(@Valid @RequestBody DoctorCreateRequest req) {
    Doctor d = doctorService.create(req);
    return toResponse(d);
  }

  @GetMapping
  @PreAuthorize("hasAnyRole('SECRETARY','MANAGER')")
  public List<DoctorResponse> list() {
    return doctorService.list().stream().map(this::toResponse).toList();
  }

  @GetMapping("/by-email/{email}")
  @PreAuthorize(
      "hasAnyRole('SECRETARY','MANAGER') or (hasRole('DOCTOR') and @authz.isOwnEmail(#email))")
  public DoctorResponse getByEmail(@PathVariable String email) {
    return toResponse(doctorService.getByEmail(email));
  }

  @PutMapping("/by-email/{email}")
  @PreAuthorize("hasRole('MANAGER') or (hasRole('DOCTOR') and @authz.isOwnEmail(#email))")
  public DoctorResponse updateByEmail(@PathVariable String email, @Valid @RequestBody DoctorUpdateRequest req) {
    return toResponse(doctorService.updateByEmail(email, req));
  }

  @DeleteMapping("/by-email/{email}")
  @PreAuthorize("hasRole('MANAGER')")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteByEmail(@PathVariable String email) {
    doctorService.deleteByEmail(email);
  }

  private DoctorResponse toResponse(Doctor d) {
    return new DoctorResponse(d.getFullName(), d.getEmail(), d.getPhone(), d.getCrm(), d.getSpecialty());
  }
}

