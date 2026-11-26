# Latch Cliente (`latch-cliente`)

Cliente de escritorio JavaFX 21.0.13 para Latch. Se comunica exclusivamente por HTTP (`java.net.http.HttpClient`) con `latch-api` usando los DTOs de `latch-contrato`, sin dependencias de Spring, Hibernate, PostgreSQL, JasperReports ni BouncyCastle.

## Requisitos previos

- JDK 21 (`JAVA_HOME`).
- `latch-contrato` instalado en `~/.m2` (`../latch-contrato`: `./mvnw.cmd -B clean install`).
- Para ejecutar `AislamientoDosJvmIT` en `verify`, `latch-api` debe estar compilado y empaquetado en `../latch-api` (`./mvnw.cmd -B clean verify`).

## Ejecución y pruebas

- Configurar la URL del servidor API (por defecto `http://127.0.0.1:8080`, o `http://127.0.0.1:8090` según `LATCH_API_PORT` en `latch-api`):
  ```powershell
  $env:LATCH_API_BASE_URL = "http://127.0.0.1:8090"
  ./mvnw.cmd javafx:run
  ```
- Compilar y ejecutar pruebas unitarias + `AislamientoDosJvmIT`:
  ```powershell
  ./mvnw.cmd -B clean verify
  ```
- Verificar aislamiento de dependencias:
  ```powershell
  ./mvnw.cmd -B dependency:tree
  ```
- Empaquetar imagen autocontenida (`target/app.zip` y `target/app/bin/app.bat`):
  ```powershell
  ./mvnw.cmd -B javafx:jlink
  ```
