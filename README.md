# EduOnline

Plataforma web de gestión de cursos en línea desarrollada con **Spring Boot**. Permite administrar usuarios, cursos, módulos, materiales, matrículas, progreso de alumnos y emisión de certificados, con acceso diferenciado por rol.

## Roles

- **Administrador** — gestiona usuarios/personas, categorías, cursos, matrículas y reportes.
- **Docente** — crea y administra sus cursos, módulos y materiales; consulta a sus alumnos.
- **Alumno** — explora y se matricula en cursos, accede a materiales, sigue su progreso y descarga certificados.

## Tecnologías

- Java 21
- Spring Boot 4.1 (Web MVC, Data JPA, Security, Validation)
- Thymeleaf + Spring Security 6 (extras)
- MySQL
- Lombok
- Apache PDFBox 3 (generación de certificados)
- Maven

## Requisitos

- JDK 21
- MySQL 8 con una base de datos `eduonline_db`
- Maven (o usar el wrapper `./mvnw` incluido)

## Configuración

La configuración de la base de datos está en [`src/main/resources/application.properties`](src/main/resources/application.properties):

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/eduonline_db?useSSL=false&serverTimezone=America/Lima
spring.datasource.username=root
spring.datasource.password=
```

Ajusta usuario y contraseña según tu entorno. El esquema **no** se genera automáticamente (`spring.jpa.hibernate.ddl-auto=none`), por lo que debes crear las tablas previamente.

> **Nota de seguridad:** actualmente las contraseñas se almacenan en texto plano (`NoOpPasswordEncoder`). Antes de usar en producción, reemplaza por `BCryptPasswordEncoder`.

## Ejecución

```bash
# con el wrapper de Maven
./mvnw spring-boot:run

# o compilar el jar
./mvnw clean package
java -jar target/eduonline-0.0.1-SNAPSHOT.jar
```

La aplicación queda disponible en `http://localhost:8080`.

## Estructura del proyecto

```
src/main/java/com/eduonline
├── controller   # Controladores MVC (admin, docente, alumno, login, dashboard...)
├── service      # Lógica de negocio
├── repository   # Repositorios Spring Data JPA
├── entity       # Entidades JPA (Usuario, Curso, Modulo, Material, Matricula...)
├── dto          # Objetos de transferencia de datos
└── security     # Configuración de Spring Security

src/main/resources
├── templates    # Vistas Thymeleaf por rol
├── static       # CSS y JS
└── application.properties
```
