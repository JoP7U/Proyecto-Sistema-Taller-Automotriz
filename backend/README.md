# ⚙️ Backend - Sistema de Taller Mecánico (`pe.edu.taller`)

API RESTful desarrollada con **Spring Boot** y **Java 17** para el **Sistema de Taller Automotriz**. Gestiona la lógica de negocio del taller (clientes, vehículos, órdenes de servicio, cotizaciones, pagos y repuestos), la persistencia relacional en **MySQL** (`taller_mecanico`) y la seguridad mediante **Spring Security** y **JWT**.

> 🔙 Volver a la [Documentación Principal del Proyecto](../README.md)

---

## 🛠️ Tecnologías y Dependencias Utilizadas

Módulo backend inicializado con **[Spring Initializr](https://spring.io)** bajo la siguiente configuración base:
* **Lenguaje:** Java 17
* **Framework Principal:** Spring Boot (`4.2.0`)
* **Gestor de Proyecto:** Apache Maven
* **Empaquetado (Packaging):** JAR
* **Base de Datos:** MySQL (XAMPP / MySQL Server)
* **IDE Recomendado:** IntelliJ IDEA

### Detalle de Dependencias (`pom.xml`)

| Dependencia (`artifactId`) | Categoría | Propósito en el proyecto |
| :--- | :--- | :--- |
| **`spring-boot-starter-webmvc`** | Web | Construcción de servicios RESTful usando Spring MVC con Apache Tomcat embebido. |
| **`spring-boot-starter-data-jpa`** | SQL / Persistencia | Persistencia de datos en bases de datos SQL mediante Jakarta Persistence API (JPA) e Hibernate. |
| **`mysql-connector-j`** *(runtime)* | SQL / Driver | Controlador JDBC oficial para establecer la conexión entre Java y el servidor MySQL. |
| **`spring-boot-starter-security`** | Seguridad | Framework de autenticación y control de acceso por roles para proteger los endpoints de la API. |
| **`spring-boot-starter-security-oauth2-resource-server`** | Seguridad | Integración para validar tokens JWT y gestionar recursos protegidos bajo el estándar OAuth2. |
| **`spring-boot-starter-validation`** | I/O / Validación | Validación de datos de entrada en DTOs y entidades mediante anotaciones de Hibernate Validator. |

---

## 📚 Documentación y Artefactos de Base de Datos

Los diagramas del modelo de datos, scripts SQL y especificaciones funcionales se encuentran centralizados en Google Drive:

* 📂 **[Documentos Sistema Taller Automotriz (Google Drive)](https://google.com)**
  * `taller_mecanico.sql` — Script SQL con tablas, procedimientos almacenados y datos iniciales.
  * `Diagrama_Entidad_Relacion.pdf` & `Diagrama_Fisico.pdf` — Modelo conceptual y físico de la base de datos.
  * `Diagrama-procesos-clave.odt` — Flujos y procesos principales del taller.
  * `1_DOCUMENTOS_REQUERIMIENTOS` & `2_HISTORIAS_DE_USUARIO` — Especificaciones funcionales del sistema.

---

## 📋 Prerrequisitos

Antes de levantar el servidor backend, asegúrate de contar con:

* **JDK 17** instalado.
* **IntelliJ IDEA** (Community o Ultimate).
* **Servidor MySQL 8.0+** (o XAMPP) en ejecución.

---

## 🔧 Instalación y Configuración

1. **Clona el repositorio:**
   ```bash
   git clone https://github.com/JoP7U/Proyecto-Sistema-Taller-Automotriz.git
   ```

2. **Configura y levanta la base de datos (`taller_mecanico.sql`):**
   * Accede a la [carpeta de Google Drive del proyecto](https://google.com) y descarga el archivo **`taller_mecanico.sql`**.
   * Ejecuta el script en tu cliente de MySQL (phpMyAdmin, MySQL Workbench, DBeaver o consola) para crear la base de datos `taller_mecanico`, sus tablas y procedimientos:
   ```bash
   mysql -u tu_usuario -p < ruta/al/archivo/taller_mecanico.sql
   ```

3. **Configura las variables de entorno (`.env`):**
   Dentro de la carpeta `backend/`, duplica el archivo `.env.example`, renómbralo a `.env` y completa tus credenciales:
   ```bash
   cd Proyecto-Sistema-Taller-Automotriz/backend
   cp .env.example .env
   ```
   Contenido del archivo `.env`:
   ```env
   DB_HOST=localhost
   DB_PORT=3306
   DB_NAME=taller_mecanico
   DB_USER=tu_usuario_mysql
   DB_PASSWORD=tu_contraseña_mysql
   JWT_SECRET=tu_clave_secreta_para_firmar_tokens
   ```

4. **Configuración de `application.properties`:**
   El archivo `backend/src/main/resources/application.properties` enlaza las variables definidas en el `.env` con la configuración de Spring Boot:
   ```properties
   spring.application.name=taller

   # Configuración de Base de Datos MySQL
   spring.datasource.url=jdbc:mysql://${DB_HOST:localhost}:${DB_PORT:3306}/${DB_NAME:taller_mecanico}?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
   spring.datasource.username=${DB_USER}
   spring.datasource.password=${DB_PASSWORD}
   spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

   # Configuración de JPA / Hibernate
   spring.jpa.hibernate.ddl-auto=none
   spring.jpa.show-sql=true
   spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

   # Configuración de Seguridad JWT
   jwt.secret=${JWT_SECRET}
   ```

---

## 💻 Ejecución en IntelliJ IDEA

1. **Abre el módulo backend:**
   En IntelliJ IDEA, selecciona **File > Open** y elige directamente la carpeta **`backend`** (o selecciona `backend/pom.xml` y ábrelo como proyecto Maven).
2. **Carga las dependencias y el SDK:**
   Verifica en **File > Project Structure** que el Project SDK esté configurado en **Java 17** y haz clic en el ícono de recargar Maven (**Reload All Maven Projects**) si no descargó las dependencias automáticamente.
3. **Vincula el archivo `.env`:**
   * Ve a **Run > Edit Configurations...** y selecciona la configuración de **`TallerApplication`**.
   * En el campo **Environment variables**, haz clic en el ícono de carpeta a la derecha y selecciona tu archivo `backend/.env` (o utiliza el plugin **EnvFile** desde *Settings > Plugins*).
4. **Inicia el servidor:**
   Ejecuta la clase principal **`TallerApplication.java`** (botón ▶️ **Run**).

La API estará disponible por defecto en `http://localhost:8080`.

---

## 📁 Arquitectura y Estructura de Paquetes

```text
backend/
├── src/
│   └── main/
│       ├── java/pe/edu/taller/
│       │   ├── config/                 # Configuraciones generales (CORS, beans, OpenAPI, etc.)
│       │   ├── controller/             # Controladores REST (endpoints de la API)
│       │   ├── dto/                    # Objetos de transferencia de datos (Request / Response)
│       │   ├── entity/                 # Entidades JPA mapeadas a las tablas de MySQL
│       │   ├── repository/             # Interfaces JpaRepository para acceso a datos
│       │   ├── security/               # Filtros JWT, proveedores de tokens y reglas de Spring Security
│       │   ├── service/                # Lógica de negocio e implementaciones de servicios
│       │   └── TallerApplication.java  # Clase principal de arranque de Spring Boot
│       └── resources/
│           └── application.properties  # Propiedades de conexión y configuración de Spring
├── .env.example                        # Plantilla de variables de entorno
├── pom.xml                             # Configuración y dependencias de Maven
└── README.md                           # Documentación técnica del backend
```

---

## 🌿 Flujo de Trabajo con Git

Para contribuir en este módulo, sigue las reglas definidas en la [Guía de Flujo de Trabajo](../README.md#guía-de-flujo-de-trabajo-con-git-y-github) del repositorio principal:

1. Crea siempre tu rama temporal desde `develop` (`git checkout -b feature/<nombre-de-la-historia>`).
2. Realiza commits descriptivos (`feat:`, `fix:`, `docs:`).
3. Abre un **Pull Request** apuntando hacia `develop` (nunca directo a `main`).
