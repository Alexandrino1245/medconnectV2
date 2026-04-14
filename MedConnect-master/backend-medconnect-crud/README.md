# Backend MedConnect (CRUD Paciente) — Spring Boot + H2

## Requisitos

- Java 17+
- Maven (ou use o Maven Wrapper do IntelliJ)

## Como rodar

Na pasta `backend-medconnect-crud`:

```bash
mvn spring-boot:run
```

O servidor sobe em `http://localhost:8081`.

## H2 Console

- URL: `http://localhost:8081/h2-console`
- JDBC URL: `jdbc:h2:mem:medconnectdb`
- User: `sa`
- Password: (vazio)

## Regras do ID (token)

- Paciente: **11 dígitos**
- Médico: **7 dígitos**
- Secretária: **6 dígitos**
- Gestor: **8 dígitos**

O token é gerado automaticamente no cadastro e **não é retornado** nas responses.

## Auth

- `POST /api/auth/login` — body: `email`, `userType` (`PACIENTE`, `MEDICO`, `SECRETARIA`, `GESTOR`)

## Outros CRUDs (mesmo padrão por email)

- `/api/doctors`, `/api/secretaries`, `/api/managers` — POST/GET e `.../by-email/{email}` para GET/PUT/DELETE

## Endpoints (Paciente)

Base: `/api/patients`

- POST `/api/patients`
- GET `/api/patients`
- GET `/api/patients/by-email/{email}`
- PUT `/api/patients/by-email/{email}`
- DELETE `/api/patients/by-email/{email}`

### Exemplo (POST)

```json
{
  "fullName": "Maria Silva",
  "email": "maria@exemplo.com",
  "phone": "11999990000",
  "birthDate": "1999-01-20"
}
```

