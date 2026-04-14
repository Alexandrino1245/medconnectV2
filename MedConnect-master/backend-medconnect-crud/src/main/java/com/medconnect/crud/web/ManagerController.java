package com.medconnect.crud.web;

import com.medconnect.crud.domain.Manager;
import com.medconnect.crud.service.ManagerService;
import com.medconnect.crud.web.dto.ManagerCreateRequest;
import com.medconnect.crud.web.dto.ManagerResponse;
import com.medconnect.crud.web.dto.ManagerUpdateRequest;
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
@RequestMapping("/api/managers")
@PreAuthorize("hasRole('MANAGER')")
public class ManagerController {

  private final ManagerService managerService;

  public ManagerController(ManagerService managerService) {
    this.managerService = managerService;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ManagerResponse create(@Valid @RequestBody ManagerCreateRequest req) {
    Manager m = managerService.create(req);
    return toResponse(m);
  }

  @GetMapping
  public List<ManagerResponse> list() {
    return managerService.list().stream().map(this::toResponse).toList();
  }

  @GetMapping("/by-email/{email}")
  public ManagerResponse getByEmail(@PathVariable String email) {
    return toResponse(managerService.getByEmail(email));
  }

  @PutMapping("/by-email/{email}")
  public ManagerResponse updateByEmail(@PathVariable String email, @Valid @RequestBody ManagerUpdateRequest req) {
    return toResponse(managerService.updateByEmail(email, req));
  }

  @DeleteMapping("/by-email/{email}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteByEmail(@PathVariable String email) {
    managerService.deleteByEmail(email);
  }

  private ManagerResponse toResponse(Manager m) {
    return new ManagerResponse(m.getFullName(), m.getEmail(), m.getPhone());
  }
}
