# PagoYa API

PagoYa - Plataforma Fintech de Pagos y Billetera Digital (Spring Boot 4 + PostgreSQL 16).

## Requisitos

- Java 21 (Eclipse Temurin recomendado)
- Maven 3.9+
- Docker y Docker Compose

## Archivo `.env`

El proyecto lee las variables desde el archivo `.env` ubicado en la raíz:

```env
SPRING_PROFILES_ACTIVE=local
DB_URL=jdbc:postgresql://localhost:55432/pagoya_db
DB_USERNAME=postgres
DB_PASSWORD=postgres
```

> **Nota sobre puertos:** el contenedor de Postgres se expone en el puerto `55432` del host (no `5432`) para evitar conflictos con instalaciones locales de PostgreSQL. pgAdmin se expone en el puerto `8082`.

---

## 1. Levantar la base de datos y pgAdmin con Docker

Desde la raíz del proyecto ejecuta:

```bash
docker compose up -d
```

Esto levanta dos contenedores:

| Servicio | Contenedor       | Puerto host |
|----------|------------------|-------------|
| Postgres | `pagoya_db`      | `55432`     |
| pgAdmin  | `pagoya_pgadmin` | `8082`      |

Para detenerlos:

```bash
docker compose down
```

---

## 2. Ingresar a pgAdmin

Abre en el navegador:

```
http://localhost:8082
```

**Credenciales de acceso a pgAdmin:**

| Campo    | Valor              |
|----------|--------------------|
| Email    | `admin@pagoya.com` |
| Password | `admin`            |

---

## 3. Crear el Server en pgAdmin

Una vez dentro de pgAdmin: clic derecho sobre **Servers → Register → Server...**

### Pestaña **General**
| Campo | Valor      |
|-------|------------|
| Name  | `PagoYa`   |

### Pestaña **Connection**
| Campo                 | Valor         |
|-----------------------|---------------|
| Host name/address     | `postgres`    |
| Port                  | `5432`        |
| Maintenance database  | `pagoya_db`   |
| Username              | `postgres`    |
| Password              | `postgres`    |
| Save password?        | ✔ (activado) |

> **Importante:** el `Host` debe ser `postgres` (nombre del servicio en `compose.yml`) porque pgAdmin corre dentro de la red de Docker y el puerto interno sigue siendo `5432`. Si conectas desde un pgAdmin instalado en tu máquina (fuera de Docker), usa `Host: localhost` y `Port: 55432`.

Pulsa **Save** y ya podrás ver la base `pagoya_db`.

---

## 4. Levantar el proyecto Spring Boot

El proyecto necesita que las variables del `.env` estén exportadas antes de ejecutar Maven.

### 🍎 macOS / Linux (bash o zsh)

```bash
set -a && source .env && set +a
mvn spring-boot:run
```

O en una sola línea:

```bash
export $(grep -v '^#' .env | xargs) && mvn spring-boot:run
```

### 🪟 Windows — PowerShell

```powershell
Get-Content .env | ForEach-Object {
  if ($_ -match '^\s*([^#=]+)=(.*)$') {
    [Environment]::SetEnvironmentVariable($matches[1].Trim(), $matches[2].Trim(), 'Process')
  }
}
mvn spring-boot:run
```

### 🪟 Windows — CMD

```cmd
for /f "usebackq tokens=1,2 delims==" %a in (".env") do set %a=%b
mvn spring-boot:run
```

> En un script `.bat` usa `%%a` y `%%b` en lugar de `%a` y `%b`.

---

## 5. Verificar

La API queda disponible en:

```
http://localhost:8080
```

---

## Comandos útiles

```bash
# Ver logs del contenedor de Postgres
docker logs -f pagoya_db

# Ver logs de pgAdmin
docker logs -f pagoya_pgadmin

# Compilar el proyecto
mvn clean package

# Ejecutar tests
mvn test
```
