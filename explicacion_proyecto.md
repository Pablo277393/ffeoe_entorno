# Explicación del Proyecto: Gestión de Empleados

Este documento detalla la estructura del código, las capas de la arquitectura y los errores resueltos durante el desarrollo de la aplicación Spring Boot.

## 1. Arquitectura por Capas

La aplicación sigue una arquitectura de 4 capas para mantener el código organizado, escalable y fácil de mantener:

*   **Dominio (`dominio/`)**: Contiene la entidad `Empleado`. Aquí se define la estructura de los datos que se guardan en la base de datos usando JPA (`@Entity`).
*   **Repositorio (`repositorio/`)**: Contiene la interfaz `EmpleadoRepository`. Hereda de `JpaRepository`, lo que nos proporciona automáticamente métodos como `save()`, `findAll()`, `findById()` y `deleteById()` sin escribir SQL.
*   **Servicio (`servicio/`)**: Contiene la lógica de negocio en `EmpleadoService`. Sirve de puente entre el controlador y el repositorio, permitiendo añadir validaciones o lógica extra antes de guardar los datos.
*   **Controlador (`controlador/`)**: Gestiona las peticiones HTTP en `EmpleadoController`. Define los endpoints REST (`GET`, `POST`, `PUT`, `DELETE`) para que herramientas como Postman puedan interactuar con la aplicación.

## 2. Configuración y Conexión

La aplicación se conecta a MySQL en el puerto **3309** con la base de datos `empresa`. Se utiliza:
*   **Hibernate**: Para traducir las clases Java a tablas SQL.
*   **Lombok**: Para reducir el código repetitivo (getters, setters, constructores) mediante anotaciones como `@Data`.

## 3. Registro de Errores e Incidencias

Durante el desarrollo se presentaron y resolvieron los siguientes problemas:

### Error: Puerto en uso (`BindException`)
*   **Problema**: Al intentar arrancar la aplicación, el puerto por defecto (8080) ya estaba siendo utilizado por otro proceso.
*   **Solución**: Se cambió el puerto de la aplicación a **8085** en el archivo `application.properties`.

### Error: Tabla inexistente (`SQLGrammarException`)
*   **Problema**: Al hacer un `POST`, la aplicación devolvía un error 500 indicando que la tabla `empleados` no existía en la base de datos `empresa`.
*   **Causa**: La versión de Spring Boot configurada inicialmente (4.0.6-SNAPSHOT) era inestable y Hibernate no estaba ejecutando la creación automática de tablas.
*   **Solución**:
    1. Se cambió la versión de Spring Boot a la **3.4.1** (estable).
    2. Se configuró `spring.jpa.hibernate.ddl-auto=create` para forzar la creación del esquema al inicio.
    3. Una vez creada la tabla, se recomienda volver a `update`.

### Error: Importaciones incorrectas
*   **Problema**: Se intentaron añadir anotaciones de escaneo explícito que causaron fallos de compilación.
*   **Solución**: Se simplificó la clase principal `GestionEmpleadosApplication` para usar el escaneo por defecto de Spring Boot, que detecta perfectamente los paquetes al estar todos bajo `com.example.Entorno`.

---

**Nota final:** La aplicación ya es totalmente funcional con operaciones CRUD completas y persistencia en MySQL.
