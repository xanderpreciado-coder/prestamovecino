# PrestamoVecino

Mini app para controlar préstamos rápidos entre amigos y vecinos.

## Stack Tecnológico
- **Backend:** Java 21, Spring Boot 4.2.1, Spring Data JPA, Spring Actuator
- **Base de Datos:** PostgreSQL, Flyway (migraciones versionadas)
- **Frontend:** Thymeleaf, HTMX, Bootstrap 5
- **Testing & CI:** JUnit 5, Mockito, GitHub Actions

## Funcionalidades
- Registro rápido de préstamos (objeto y prestatario).
- Filtrado dinámico por estado (`Todos`, `PRESTADO`, `DEVUELTO`) sin recargar la página (HTMX).
- Marcado de devolución con registro automático de fecha (operación idempotente).
- Monitoreo básico de salud en `/actuator/health`.

## Ejecución Local
1. Asegúrate de tener una base de datos PostgreSQL llamada `prestamovecino`.
2. Configura tus credenciales en `src/main/resources/application.properties` o mediante la variable de entorno `DB_PASSWORD`.
3. Entra a la carpeta del proyecto Maven y ejecuta:
   ```bash
   cd prestamovecino/prestamovecino
   ./mvnw spring-boot:run
