package com.medconnect.crud.service;

import com.medconnect.crud.domain.AppRole;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class PermissionCatalog {

  private final Map<AppRole, List<String>> byRole = new EnumMap<>(AppRole.class);

  public PermissionCatalog() {
    byRole.put(
        AppRole.PATIENT,
        List.of(
            "patient:self:read",
            "patient:self:update",
            "appointment:self:manage",
            "notification:read"));
    byRole.put(
        AppRole.DOCTOR,
        List.of(
            "chart:patient:read",
            "chart:patient:write",
            "prescription:manage",
            "agenda:self:manage",
            "exam:request",
            "evolution:write"));
    byRole.put(
        AppRole.SECRETARY,
        List.of(
            "agenda:clinic:read",
            "patient:cadastral:manage",
            "appointment:manage",
            "checkin:manage"));
    byRole.put(
        AppRole.MANAGER,
        List.of(
            "user:manage",
            "report:read",
            "finance:read",
            "audit:read",
            "settings:manage"));
  }

  public List<String> permissionsForRoles(Iterable<AppRole> roles) {
    java.util.LinkedHashSet<String> set = new java.util.LinkedHashSet<>();
    for (AppRole r : roles) {
      List<String> list = byRole.get(r);
      if (list != null) {
        set.addAll(list);
      }
    }
    return List.copyOf(set);
  }

  public List<String> permissionsForRole(AppRole role) {
    List<String> list = byRole.get(role);
    return list != null ? list : List.of();
  }
}
