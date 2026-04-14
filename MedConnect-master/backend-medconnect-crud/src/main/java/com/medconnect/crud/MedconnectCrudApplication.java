package com.medconnect.crud;

import com.medconnect.crud.security.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})
@EnableConfigurationProperties(JwtProperties.class)
public class MedconnectCrudApplication {
  public static void main(String[] args) {
    SpringApplication.run(MedconnectCrudApplication.class, args);
  }
}

