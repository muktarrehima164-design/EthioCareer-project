# EthioCareer

Job and internship management system: a Spring Boot application with HTML pages served from `src/main/resources/static`.

## Run locally

Needs Java 17, Maven and PostgreSQL with a database named `ethiocareer`.

PowerShell:

```powershell
cd EthioCareer_App
$env:DB_PASSWORD="your-postgres-password"
mvn spring-boot:run
```

Open http://localhost:8080. Run the tests with `mvn test`.

The first admin account is `admin@ethiocareer.com`; its password comes from `ADMIN_PASSWORD`.

## Deploy

See [DEPLOY_RENDER.md](DEPLOY_RENDER.md).
