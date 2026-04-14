package com.medconnect.crud.service;

import com.medconnect.crud.domain.UserType;
import java.security.SecureRandom;
import org.springframework.stereotype.Component;

@Component
public class NumericTokenIdGenerator {
  private final SecureRandom random = new SecureRandom();

  public int lengthFor(UserType type) {
    return switch (type) {
      case PACIENTE -> 11;
      case MEDICO -> 7;
      case SECRETARIA -> 6;
      case GESTOR -> 8;
    };
  }

  public String generateDigits(int length) {
    StringBuilder sb = new StringBuilder(length);
    for (int i = 0; i < length; i++) {
      sb.append((char) ('0' + random.nextInt(10)));
    }
    return sb.toString();
  }
}

