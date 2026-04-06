# Proyecto: Autenticación con JWT en Spring Boot

Proyecto educativo orientado a estudiantes que están aprendiendo autenticación y autorización básica con **JSON Web Tokens (JWT)** en **Spring Boot**.

El objetivo de este repositorio es que el alumno comprenda el flujo completo:

1. Enviar credenciales a un endpoint de login.
2. Recibir un token JWT firmado.
3. Enviar ese token en la cabecera `Authorization: Bearer <token>`.
4. Acceder a endpoints protegidos solo si el token es válido.

---

## Contexto Académico

Este ejercicio está pensado para clases de introducción a backend con Java/Spring y para reforzar:

- APIs REST
- Validación de datos de entrada
- Seguridad stateless
- Uso básico de filtros de seguridad
- Separación por capas (Controller - Service - Repository)

---

## Objetivos de Aprendizaje

Al completar este proyecto, el estudiante debería poder:

- Entender qué es un JWT y para qué se usa.
- Generar tokens firmados en Spring Boot.
- Validar tokens en cada request usando un filtro.
- Configurar rutas públicas y protegidas con Spring Security.
- Enviar respuestas HTTP coherentes (`200`, `400`, `401`).
- Aplicar validación con anotaciones (`@NotBlank`, `@Valid`).
- Implementar manejo centralizado de errores.

---

## Requisitos Previos

- Java 21+
- Maven 3.6+ (o usar `./mvnw`)
- IDE recomendado: IntelliJ IDEA / VS Code / Eclipse
- Conocimientos básicos de Java, HTTP y JSON

---

## Dependencias Principales

Este proyecto utiliza:

- `spring-boot-starter-webmvc`
- `spring-boot-starter-security`
- `spring-boot-starter-validation`
- `io.jsonwebtoken:jjwt-api` (+ `jjwt-impl`, `jjwt-jackson`)
- `lombok`
- dependencias de test de Spring Boot

Todas están declaradas en `pom.xml`.

---

## Estructura del Proyecto

```text
authentication/
├── src/
│   ├── main/
│   │   ├── java/com/duoc/authentication/
│   │   │   ├── AuthenticationApplication.java
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── controller/
│   │   │   │   └── AuthenticationController.java
│   │   │   ├── exception/
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   ├── filter/
│   │   │   │   └── JwtFilter.java
│   │   │   ├── model/
│   │   │   │   ├── JwtModel.java
│   │   │   │   └── UsuariosModel.java
│   │   │   ├── repository/
│   │   │   │   └── UsuariosRepository.java
│   │   │   └── service/
│   │   │       ├── AuthenticationService.java
│   │   │       └── JwtService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/java/com/duoc/authentication/
│       └── AuthenticationApplicationTests.java
├── pom.xml
└── README.md
```

---

## Flujo JWT Implementado

### 1. Login

- Cliente envía `username` y `password` a `POST /authentication/login`.
- `AuthenticationController` delega validación a `AuthenticationService`.
- `AuthenticationService` consulta `UsuariosRepository`.
- Si credenciales son correctas, `JwtService` genera token JWT y lo retorna.

### 2. Acceso a recurso protegido

- Cliente llama `GET /authentication/perfil` con cabecera:
  - `Authorization: Bearer <token>`
- `JwtFilter` intercepta la request.
- Si el token es válido:
  - extrae el usuario
  - crea autenticación en `SecurityContext`
  - permite continuar
- Si el token es inválido/expirado, responde `401 Unauthorized`.

### 3. Configuración de seguridad

`SecurityConfig` define:

- Ruta pública: `/authentication/login`
- Cualquier otra ruta: autenticada
- Política de sesión: `STATELESS`
- CSRF deshabilitado para API REST

---

## Endpoints Disponibles

### 1) Login (público)

- **Método:** `POST`
- **URL:** `/authentication/login`
- **Body JSON:**

```json
{
  "username": "admin",
  "password": "admin"
}
```

- **Respuesta exitosa (`200`):**

```json
{
  "token": "<jwt_generado>"
}
```

- **Respuesta credenciales inválidas (`401`)**

---

### 2) Perfil (protegido)

- **Método:** `GET`
- **URL:** `/authentication/perfil`
- **Header obligatorio:** `Authorization: Bearer <token>`

- **Respuesta exitosa (`200`):**

```text
¡Felicidades! Estás viendo este mensaje porque tu JWT es válido.
```

- **Sin token o token inválido:** `401 Unauthorized`

---

## Ejecución Paso a Paso

### 1. Clonar el repositorio

```bash
git clone <URL_DEL_REPO>
cd authentication
```

### 2. Compilar

```bash
./mvnw clean compile
```

### 3. Ejecutar

```bash
./mvnw spring-boot:run
```

Aplicación disponible en:

- `http://localhost:8080`

---

## Pruebas Rápidas con cURL

### A) Login correcto

```bash
curl -X POST http://localhost:8080/authentication/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin"
  }'
```

Guarda el valor de `token` de la respuesta.

### B) Login inválido

```bash
curl -i -X POST http://localhost:8080/authentication/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "incorrecta"
  }'
```

Debes recibir `401`.

### C) Perfil con token válido

```bash
curl -X GET http://localhost:8080/authentication/perfil \
  -H "Authorization: Bearer TU_TOKEN_AQUI"
```

### D) Perfil sin token

```bash
curl -i -X GET http://localhost:8080/authentication/perfil
```

Debes recibir `401`.

---

## Configuración JWT

En `src/main/resources/application.properties`:

```properties
jwt.secret=mi_clave_secreta_super_larga_y_segura_para_el_ejemplo
jwt.expiration=3600000
```

- `jwt.secret`: clave usada para firmar y validar tokens.
- `jwt.expiration`: duración del token en milisegundos.
  - `3600000` = 1 hora.

---

## Usuario de Prueba

Este proyecto incluye un usuario en memoria para fines didácticos:

- `username`: `admin`
- `password`: `admin`

Se inicializa en `UsuariosRepository`.

---

## Conceptos Clave Reforzados

- `@RestController` y mapeo de rutas con `@RequestMapping`, `@PostMapping`, `@GetMapping`.
- Validación con `@Valid` + `@NotBlank`.
- Inyección de dependencias con `@Autowired`.
- Seguridad con `SecurityFilterChain`.
- Filtro por request con `OncePerRequestFilter`.
- Manejo centralizado de errores con `@RestControllerAdvice`.
- JWT con firma, expiración y extracción de claims.

---

## Limitaciones del Ejemplo (Intencionales)

Para facilitar el aprendizaje inicial, este proyecto:

- Usa usuario en memoria (no base de datos).
- Maneja contraseñas en texto plano (no recomendado en producción).
- Usa una clave secreta fija en properties.
- No incluye refresh tokens.

En un entorno real deberías agregar:

- Persistencia en base de datos.
- Contraseñas con hash (por ejemplo, BCrypt).
- Secretos por variables de entorno.
- Rotación de claves y refresh token.

---

## Ejercicios Propuestos para Alumnos

1. Agregar endpoint de registro de usuarios (`/authentication/register`).
2. Guardar usuarios en base de datos (JPA + PostgreSQL/MySQL).
3. Reemplazar password plano por `BCryptPasswordEncoder`.
4. Incluir `roles` en el JWT y proteger rutas por rol.
5. Implementar refresh token.
6. Agregar pruebas unitarias para `JwtService` y `JwtFilter`.
7. Documentar la API con OpenAPI/Swagger.

---

## Recursos Recomendados

- Spring Boot: https://spring.io/projects/spring-boot
- Spring Security: https://spring.io/projects/spring-security
- JWT (RFC 7519): https://www.rfc-editor.org/rfc/rfc7519
- JJWT: https://github.com/jwtk/jjwt

---

## Licencia

Repositorio de uso **educativo** para prácticas de clase.

---

**Última actualización:** 5 de abril de 2026
