# Backend - MedicCRUD (Java, Spring Boot, PostgreSQL)

Este proyecto es una aplicación CRUD (Create, Read, Update, Delete) desarrollada utilizando Java, Spring Boot y PostgreSQL. La aplicación se encuentra en un entorno de contenedorizado utilizando Docker Compose.

Aplicación backend de ejemplo para gestión médica (médicos, pacientes y citas).
Implementada con Java, Spring Boot y PostgreSQL. Se incluye configuración para ejecutar en contenedores usando Docker Compose.

## Requisitos

- Java 17 (JDK 17)
- Maven (o utilizar el wrapper `./mvnw`)
- Docker y Docker Compose (si se usa la opción de contenedores)

**Nota:** Usar Docker, dado los problemas de incompatibilidad con java que pudieran suceder

## Ejecución rápida (con Docker Compose)

Si quieres levantar la aplicación + base de datos en contenedores:

```bash
docker compose -f compose.yaml up --build
```

Esto construye las imágenes y arranca los servicios definidos en `compose.yaml`.

## Ejecución local (sin Docker)

1. Configura tu base de datos PostgreSQL y variables de conexión (ver `src/main/resources/application.properties`).
2. Ejecuta con Maven (usa `./mvnw` si no tienes Maven instalado):

```bash
./mvnw spring-boot:run
```

**Nota:** Este repositorio está adaptado con docker. Modificar las variables de entorno para que pueda leer el postgresql local.

## Tecnologías

- Java 17
- Spring Boot
- PostgreSQL 15
- JSON Web Tokens (JWT)
- Docker / Docker Compose

## Autenticación

La API utiliza JWT para proteger endpoints. Primero obtén el token con `/authentication/login` y luego envíalo en el header `Authorization: Bearer <token>`.

### Endpoints de autenticación

| Método | Endpoint | Descripción |
|---:|:---|:---|
| POST | `/authentication/sign` | Registrar un usuario (ej. Admin/Staff). |
| POST | `/authentication/login` | Iniciar sesión y obtener token JWT. |

Ejemplo de body para registro/login:

```json
{
  "username": "admin",
  "password": "password123"
}
```

## Endpoints - Médicos

| Método | Endpoint | Descripción |
|---:|:---|:---|
| GET | `/medico` | Listar todos los médicos. |
| GET | `/medico/{id}` | Obtener un médico por ID. |
| POST | `/medico` | Crear un nuevo médico. |
| PUT | `/medico/{id}` | Actualizar un médico. |
| DELETE | `/medico/{id}` | Eliminar (dar de baja) un médico. |

Ejemplo de body para crear/actualizar médico:

```json
{
  "nombre": "Aldair",
  "apellidoPaterno": "Gonzalez",
  "apellidoMaterno": "Robles",
  "correo": "aldair@hospital.com",
  "telefono": "6677465358",
  "especialidad": "Cardiología"
}
```

## Endpoints - Pacientes

| Método | Endpoint | Descripción |
|---:|:---|:---|
| GET | `/paciente` | Listar todos los pacientes. |
| GET | `/paciente/{id}` | Obtener un paciente por ID. |
| POST | `/paciente` | Registrar un nuevo paciente. |
| PUT | `/paciente/{id}` | Actualizar un paciente. |
| DELETE | `/paciente/{id}` | Eliminar un paciente. |

Ejemplo de body para paciente:

```json
{
  "nombre": "Juan",
  "apellidoPaterno": "Perez",
  "apellidoMaterno": "Lopez",
  "correo": "juan.perez@email.com",
  "telefono": "5544332211"
}
```

## Endpoints - Citas

| Método | Endpoint | Descripción |
|---:|:---|:---|
| GET | `/cita` | Listar todas las citas. |
| GET | `/cita/{id}` | Obtener una cita por ID. |
| POST | `/cita` | Agendar una nueva cita (valida paciente_id y medico_id). |
| PUT | `/cita/{id}` | Modificar una cita. |
| DELETE | `/cita/{id}` | Cancelar/eliminar una cita. |

Ejemplo de body para agendar una cita:

```json
{
  "paciente_id": 1,
  "medico_id": 1,
  "fecha_y_hora": "2025-11-30T14:00:00"
}
```

## Repositorio en el cual está basado este proyecto

<https://github.com/Angel-Raa/CRUD-spring-boot-postgresql>
