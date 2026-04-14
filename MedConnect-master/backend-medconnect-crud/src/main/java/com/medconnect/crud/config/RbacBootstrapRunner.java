package com.medconnect.crud.config;

import com.medconnect.crud.domain.AppRole;
import com.medconnect.crud.domain.UserAccount;
import com.medconnect.crud.repo.UserAccountRepository;
import com.medconnect.crud.service.DoctorService;
import com.medconnect.crud.service.ManagerService;
import com.medconnect.crud.service.PatientService;
import com.medconnect.crud.service.SecretaryService;
import com.medconnect.crud.web.dto.DoctorCreateRequest;
import com.medconnect.crud.web.dto.ManagerCreateRequest;
import com.medconnect.crud.web.dto.PatientCreateRequest;
import com.medconnect.crud.web.dto.SecretaryCreateRequest;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Order(1)
public class RbacBootstrapRunner implements CommandLineRunner {

  private static final String DEMO_PASSWORD = "password123";

  private final PatientService patientService;
  private final DoctorService doctorService;
  private final SecretaryService secretaryService;
  private final ManagerService managerService;
  private final UserAccountRepository userAccountRepository;
  private final PasswordEncoder passwordEncoder;

  public RbacBootstrapRunner(
      PatientService patientService,
      DoctorService doctorService,
      SecretaryService secretaryService,
      ManagerService managerService,
      UserAccountRepository userAccountRepository,
      PasswordEncoder passwordEncoder) {
    this.patientService = patientService;
    this.doctorService = doctorService;
    this.secretaryService = secretaryService;
    this.managerService = managerService;
    this.userAccountRepository = userAccountRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  @Transactional
  public void run(String... args) {
    if (userAccountRepository.count() > 0) {
      return;
    }

    PatientCreateRequest pReq = new PatientCreateRequest();
    pReq.setFullName("Demo Paciente");
    pReq.setEmail("paciente.demo@clinica.com");
    pReq.setPhone("11999990001");
    pReq.setBirthDate(LocalDate.of(1990, 1, 15));
    var patient = patientService.create(pReq);

    DoctorCreateRequest dReq = new DoctorCreateRequest();
    dReq.setFullName("Demo Médico");
    dReq.setEmail("medico.demo@clinica.com");
    dReq.setPhone("11999990002");
    dReq.setCrm("CRM123456");
    dReq.setSpecialty("Clínica Geral");
    var doctor = doctorService.create(dReq);

    SecretaryCreateRequest sReq = new SecretaryCreateRequest();
    sReq.setFullName("Demo Secretária");
    sReq.setEmail("secretaria.demo@clinica.com");
    sReq.setPhone("11999990003");
    sReq.setDepartment("Recepção");
    var secretary = secretaryService.create(sReq);

    ManagerCreateRequest mReq = new ManagerCreateRequest();
    mReq.setFullName("Demo Gestor");
    mReq.setEmail("gestor.demo@clinica.com");
    mReq.setPhone("11999990004");
    var manager = managerService.create(mReq);

    saveAccount(
        "paciente.demo@clinica.com",
        AppRole.PATIENT,
        patient.getTokenId(),
        null,
        null,
        null);
    saveAccount(
        "medico.demo@clinica.com",
        AppRole.DOCTOR,
        null,
        doctor.getTokenId(),
        null,
        null);
    saveAccount(
        "secretaria.demo@clinica.com",
        AppRole.SECRETARY,
        null,
        null,
        secretary.getTokenId(),
        null);
    saveAccount(
        "gestor.demo@clinica.com",
        AppRole.MANAGER,
        null,
        null,
        null,
        manager.getTokenId());
  }

  private void saveAccount(
      String email,
      AppRole primary,
      String patientTid,
      String doctorTid,
      String secretaryTid,
      String managerTid) {
    UserAccount ua =
        new UserAccount(
            email,
            passwordEncoder.encode(DEMO_PASSWORD),
            primary,
            patientTid,
            doctorTid,
            secretaryTid,
            managerTid);
    ua.addRole(primary);
    userAccountRepository.save(ua);
  }
}
