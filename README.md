# Spring Boot Starter Template

A production-ready Spring Boot 4.x starter with JWT security, OpenAPI docs, pagination, and a full CRUD demo entity.
Clone this repo whenever you start a new Spring Boot project — never set up security boilerplate from scratch again.

---

## What's Inside

| Layer | Files | Purpose |
|---|---|---|
| Security | `WebSecurityConfig`, `JwtProvider`, `JwtAuthTokenFilter`, `JwtAuthEntryPoint` | Stateless JWT auth chain |
| Security | `UserDetailsServiceImpl`, `UserPrinciple` | Spring Security user loading |
| Auth | `AuthenticationController`, `LoginForm`, `JwtResponse` | Login endpoint (`POST /auth/signin`) |
| Exception | `AppException`, `ValidationException`, `GlobalExceptionHandler` | Typed error handling (400/403/500) |
| Response | `ResponseCode`, `ResponseError` | Enum error codes + error response body |
| DTO | `FiltersDto`, `SearchResultDto<T>` | Generic pagination request/response |
| Service | `CommonService` | Abstract base: `getPageable()`, null-safe helpers |
| Config | `AppConfig`, `CachingConfig`, `OpenApiConfig` | i18n, cache, Swagger UI |
| CRUD Demo | `Item` entity + `ItemRepository` + `ItemService` + `ItemController` | Full working CRUD to use as a copy-paste template |

---

## Tech Stack

| Dependency | Version |
|---|---|
| Spring Boot | 4.0.6 |
| Spring Security | 7.x (via Boot BOM) |
| JJWT | 0.12.6 |
| springdoc-openapi | 2.8.x |
| Lombok | latest (via Boot BOM) |
| PostgreSQL driver | latest (via Boot BOM) |
| Jakarta EE | 11 (all `jakarta.*` imports) |

> **No Springfox. No `javax.*`. No `WebSecurityConfigurerAdapter`.** Everything is modern Spring Boot 4.x.

---

## Using This Template for a New Project

Follow these steps **in order** every time you start a new project.

### Step 1 — Clone and detach from template git history

```bash
git clone git@github.com:YOUR_USERNAME/springboot-starter-template.git my-new-project
cd my-new-project
rm -rf .git
git init
git add .
git commit -m "init: from springboot-starter-template"
```

---

### Step 2 — Rename the package

The template uses `com.template` everywhere. Replace it with your actual package (e.g. `com.yourcompany.projectname`).

**In IntelliJ (recommended):**
1. Open the project
2. In the Project panel, right-click the `com.template` package
3. Refactor → Rename
4. Type your new package name
5. Click Refactor — IntelliJ updates all imports automatically

**Or with a bash find/replace:**
```bash
find src -type f -name "*.java" \
  -exec sed -i 's/com\.template/com.yourcompany.projectname/g' {} +
```

Also rename the physical folder:
```
src/main/java/com/template/ → src/main/java/com/yourcompany/projectname/
```

---

### Step 3 — Update `pom.xml`

Open `pom.xml` and change these three lines:

```xml
<groupId>com.yourcompany</groupId>
<artifactId>my-new-project</artifactId>
<name>my-new-project</name>
```

---

### Step 4 — Fill in `application.properties`

Open `src/main/resources/application.properties` and fill in every value marked `REPLACE_ME`:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/YOUR_DB_NAME
spring.datasource.username=YOUR_DB_USER
spring.datasource.password=YOUR_DB_PASSWORD
spring.jpa.hibernate.ddl-auto=update

# JWT — use a real 256-bit secret, never commit it to git
jwt.secretKey=REPLACE_ME_WITH_A_256BIT_SECRET_AT_LEAST_32_CHARS
jwt.expirationDateInMs=86400000

# OpenAPI / Swagger UI
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.api-docs.path=/v3/api-docs
```

> **JWT secret tip:** generate one with `openssl rand -hex 32` and store it in an environment variable or secrets manager, never hardcoded.

---

### Step 5 — Create your User entity and UserRepository

The template cannot ship a `User` entity because every project has different user fields. You must create these two files:

**`model/User.java`** — minimum required fields:
```java
@Entity
@Data
@Table(name = "users")
public class User implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;  // BCrypt hashed

    private String firstName;
    private String lastName;
    private String userLanguage;

    @ManyToOne
    private Role role;  // or whatever your role structure is
}
```

Add any extra fields your project needs (phone, department, etc.).

**`repository/UserRepository.java`:**
```java
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Boolean existsByEmail(String email);
}
```

---

### Step 6 — Wire UserPrinciple to your User entity

Open `security/services/UserPrinciple.java` and update the `build()` static factory to map your User fields:

```java
public static UserPrinciple build(User user) {
    List<GrantedAuthority> authorities = Collections.singletonList(
        new SimpleGrantedAuthority("ROLE_" + user.getRole().getName())
    );
    return new UserPrinciple(
        user.getId(),
        user.getEmail(),
        user.getPassword(),
        user.getFirstName(),
        user.getLastName(),
        user.getUserLanguage(),
        authorities
    );
}
```

Adjust field names to match whatever you put in your `User` entity.

---

### Step 7 — Add a registration endpoint (optional)

The template ships with `POST /auth/signin` only. If your project needs user registration, add `POST /auth/register` to `AuthenticationController`:

```java
@PostMapping("/register")
public ResponseEntity<?> register(@Valid @RequestBody RegisterForm form) {
    if (userRepository.existsByEmail(form.getEmail())) {
        throw new ValidationException(ResponseCode.VALIDATION_DATA_ERROR, null);
    }
    User user = new User();
    user.setEmail(form.getEmail());
    user.setPassword(passwordEncoder.encode(form.getPassword()));
    // set other fields...
    userRepository.save(user);
    return ResponseEntity.ok().build();
}
```

---

### Step 8 — Update cache names in CachingConfig

Open `config/CachingConfig.java` and replace `"defaultCache"` with the actual cache names your project will use:

```java
return new ConcurrentMapCacheManager("clientsList", "articlesList", "referenceData");
```

Leave it as `"defaultCache"` if you're not using caching yet — it won't break anything.

---

### Step 9 — Verify the app starts

```bash
mvn spring-boot:run
```

Expected startup:
- No errors in console
- Swagger UI accessible at: `http://localhost:8080/swagger-ui.html`
- API docs at: `http://localhost:8080/v3/api-docs`
- Login endpoint live at: `POST http://localhost:8080/auth/signin`

---

### Step 10 — Add your first real entity

Use `Item` as your copy-paste template. For every new entity:

1. **Copy** `model/Item.java` → rename class + fields
2. **Copy** `repository/ItemRepository.java` → update generic types
3. **Copy** `service/ItemService.java` → rename methods
4. **Copy** `service/impl/ItemServiceImpl.java` → update validation field names + sort column
5. **Copy** `controller/ItemController.java` → update `@RequestMapping` path + method calls

The `Item` CRUD is intentionally minimal. Every real entity you add follows the same 5-file pattern.

---

## Quick Checklist (print this for every new project)

```
[ ] Step 1 — git clone + rm -rf .git + git init
[ ] Step 2 — rename package com.template → com.yourpackage (IntelliJ Refactor)
[ ] Step 3 — update pom.xml groupId / artifactId / name
[ ] Step 4 — fill application.properties (DB + JWT secret)
[ ] Step 5 — create User.java + UserRepository.java
[ ] Step 6 — update UserPrinciple.build() to map your User fields
[ ] Step 7 — add /auth/register if needed
[ ] Step 8 — update CachingConfig cache names
[ ] Step 9 — mvn spring-boot:run and verify Swagger UI loads
[ ] Step 10 — copy Item CRUD pattern for your first real entity
```

---

## Known Gotchas

| Issue | Cause | Fix |
|---|---|---|
| App won't start, `NullPointerException` in security | Missing `UserRepository` bean | Complete Step 5 |
| `401` on every request including `/auth/signin` | Wrong `permitAll` paths | Check `WebSecurityConfig` — only `/auth/**` should be open |
| JWT tokens never expire | `setExpiration()` commented out | Already fixed in this template — do not comment it out again |
| Thread-safety bug on locale | `userLanguage` declared `static` | Already fixed in this template — keep it as instance field |
| Swagger UI 404 | Springfox leftover config | This template uses springdoc only — do not add Springfox |
| `javax.* cannot be found` | Mixed old imports | This template is Jakarta EE 11 only — all imports are `jakarta.*` |

---

## File Structure Reference

```
src/main/java/com/template/
├── config/
│   ├── AppConfig.java              ← i18n + locale + Jackson
│   ├── CachingConfig.java          ← in-memory cache names
│   └── OpenApiConfig.java          ← Swagger UI + JWT bearer scheme
├── controller/
│   ├── AbstractController.java     ← base: CORS, logger, locale helper
│   ├── AuthenticationController.java ← POST /auth/signin
│   └── ItemController.java         ← demo CRUD — copy this for new entities
├── dto/
│   ├── FiltersDto.java             ← pagination request (sortCol, pageNo, pageSize, criterias)
│   └── SearchResultDto.java        ← pagination response (totalRecords + data list)
├── exception/
│   ├── AppException.java           ← base checked exception (was UserMgmtException)
│   ├── ValidationException.java    ← 400 subtype
│   └── handler/
│       └── GlobalExceptionHandler.java ← @RestControllerAdvice (400/403/500)
├── message/
│   ├── request/LoginForm.java      ← email + password
│   └── response/JwtResponse.java   ← token + user fields
├── model/
│   └── Item.java                   ← demo entity — copy this for new entities
├── repository/
│   └── ItemRepository.java         ← demo repo — copy this for new entities
├── response/
│   ├── ResponseCode.java           ← error code enum (SUCCESS, ERROR, VALIDATION_*)
│   └── ResponseError.java          ← error response body POJO
├── security/
│   ├── WebSecurityConfig.java      ← SecurityFilterChain, BCrypt, JWT filter
│   ├── jwt/
│   │   ├── JwtProvider.java        ← generate + validate tokens (JJWT 0.12.x)
│   │   ├── JwtAuthTokenFilter.java ← OncePerRequestFilter, sets SecurityContext
│   │   └── JwtAuthEntryPoint.java  ← returns 401 JSON
│   └── services/
│       ├── UserDetailsServiceImpl.java ← loads user by email
│       └── UserPrinciple.java      ← UserDetails impl (update build() for your User)
└── service/
    ├── ItemService.java            ← demo interface — copy this
    └── impl/
        ├── CommonService.java      ← abstract base: getPageable(), getLongValue(), getStringValue()
        └── ItemServiceImpl.java    ← demo impl — copy this
```

---

## Updating the Template

When you discover a pattern worth keeping (new base service method, better error handling, etc.):

1. Make the change in the template repo directly
2. `git commit -m "improve: <what you changed>"`
3. `git push`

Existing projects won't be affected — they're already detached from this repo's history.
