package com.medconnect.crud.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "user_id")
  private Long userId;

  @Column(name = "role_name", length = 40)
  private String roleName;

  @Column(nullable = false, length = 20)
  private String action;

  @Column(nullable = false, length = 200)
  private String resource;

  @Column(name = "resource_id", length = 120)
  private String resourceId;

  @Column(nullable = false)
  private Instant timestamp;

  @Column(name = "ip_address", length = 64)
  private String ipAddress;

  protected AuditLog() {}

  public AuditLog(
      Long userId,
      String roleName,
      String action,
      String resource,
      String resourceId,
      Instant timestamp,
      String ipAddress) {
    this.userId = userId;
    this.roleName = roleName;
    this.action = action;
    this.resource = resource;
    this.resourceId = resourceId;
    this.timestamp = timestamp;
    this.ipAddress = ipAddress;
  }

  public Long getId() {
    return id;
  }

  public Long getUserId() {
    return userId;
  }

  public String getRoleName() {
    return roleName;
  }

  public String getAction() {
    return action;
  }

  public String getResource() {
    return resource;
  }

  public String getResourceId() {
    return resourceId;
  }

  public Instant getTimestamp() {
    return timestamp;
  }

  public String getIpAddress() {
    return ipAddress;
  }
}
