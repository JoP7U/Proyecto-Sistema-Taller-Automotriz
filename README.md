# Sistema de Taller Mecánico

## Descripción del Problema:

> Un taller mecánico necesita llevar el control de sus clientes, vehículos, órdenes de servicio,
> cotizaciones, pagos y repuestos. Hoy usa cuaderno y hojas de cálculo, lo que genera pérdida
> de información, errores en los costos y ninguna visión de cuánto produce el taller. El
> sistema debe acompañar cada servicio desde el ingreso del vehículo hasta la entrega y el
> cobro, y mostrar indicadores para la toma de decisiones.

## Objetivo general:

> Desarrollar una aplicación web con autenticación por roles, formularios de ingreso de datos,
> listados con filtros y una visualización de datos (dashboard y reportes) que resuelva un
> problema real, aplicando Scrum y buenas prácticas de ingeniería de software.

## 🎯 Objetivos Específicos y Planificación (Sprints)

| Sprint       | Semanas | Meta del Sprint                                                 | Objetivos Específicos y Entregables                                                                                                                                                                  |  Avance   |
| :----------- | :-----: | :-------------------------------------------------------------- | :--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | :-------: |
| **Sprint 0** |  1 y 2  | Análisis, diseño y prototipos aprobados                         | • Levantar y documentar requerimientos mediante historias de usuario y casos de uso.<br>• Modelar la base de datos (DER), procesos clave (diagramas de secuencia) e interfaces (prototipo en Figma). | **20 %**  |
| **Sprint 1** |  3 y 4  | Backend base, seguridad JWT y arranque del frontend             | • Construir el backend base en **Spring Boot** con seguridad **JWT** y control de acceso por roles.<br>• Iniciar la estructura del frontend en **Angular** con configuración de rutas protegidas.    | **40 %**  |
| **Sprint 2** |  5 y 6  | Integración front-back, núcleo y primeros módulos avanzados     | • Conectar el frontend en Angular con la API en Spring Boot.<br>• Desarrollar los formularios validados y los módulos principales del sistema.                                                       | **60 %**  |
| **Sprint 3** |  7 a 9  | Módulos avanzados restantes, pruebas, dashboard y entrega final | • Completar el **dashboard** y los módulos avanzados restantes.<br>• Verificar la calidad del sistema mediante **pruebas unitarias, de integración y de aceptación**.                                | **90 %**  |
| **Cierre**   |   10    | Sustentación y retroalimentación final                          | • Despliegue final (Docker), presentación del sistema funcional y entrega de documentación completa.                                                                                                 | **100 %** |

## Tecnologías usadas para desarrollar el proyecto

| Capa                 | Tecnología                                                   | Herramienta de apoyo      |
| :------------------- | :----------------------------------------------------------- | :------------------------ |
| Frontend             | Angular (rutas, servicios, HttpClient, interceptors, guards) | LazyVim, vs code          |
| Backend              | Java con Spring Boot, Spring Security y JWT                  | IntelliJ IDEA Open Source |
| Base de datos        | MySQL                                                        | pgAdmin , Xampp           |
| Diseño               | Prototipo de interfaces                                      | Figma                     |
| Control de versiones | Git con ramas y Pull Requests                                | GitHub                    |
| Pruebas              | JUnit y pruebas de API                                       | Bruno API Client, Postman |
| Calidad              | Análisis estático                                            | SonarLint y SonarQube     |

## 📂 Documentación del Proyecto

> [!TIP]
> 📘 **[Documentación General y Alcance](./docs/README.md)** — Visión global y requerimientos.

> [!NOTE]
> ⚙️ **[Arquitectura Backend](./backend/README.md)** — APIs, base de datos y lógica de servidor.

> [!IMPORTANT]
> 🎨 **[Guía Frontend](./frontend/README.md)** — Interfaz de usuario, componentes y estilos.

> [!CAUTION]
> 🐳 **[Despliegue con Docker](./docker/README.md)** — Contenedores y configuración de entorno.

---

# Guía de Flujo de Trabajo con Git y GitHub

Este documento describe la estructura de ramas y el ciclo de desarrollo que seguimos para mantener el código ordenado, seguro y documentado.

## 1. Estructura de Ramas

El repositorio utiliza tres tipos de ramas:

- **`main` (Estable):** Contiene únicamente código probado y listo para producción/entrega. No se trabaja directamente sobre ella.
- **`develop` (Integración):** Rama principal de desarrollo donde se unen todas las funcionalidades terminadas para probarlas en conjunto.
- **`feature/<nombre-de-la-historia>` (Temporales):** Ramas creadas desde `develop` para construir una tarea o historia específica (ej. `feature/listado-ordenes`). Se eliminan después de fusionarse.

---

## 2. Configuración Inicial del Repositorio

1. **Crear y subir la rama `develop`:**
   Se genera la rama de integración a partir de `main` y se respalda en GitHub.

   ```bash
   git checkout -b develop
   git push -u origin develop
   ```

2. **Reglas de protección (Repositorios Públicos):**
   En **Settings > Branches**, se configura la regla _Require a pull request before merging_ para `main` y `develop` para evitar subidas directas por accidente. _(En repositorios privados gratuitos esta regla se respeta por disciplina de trabajo)._

---

## 3. Ciclo Diario de Trabajo (Paso a Paso)

Cada vez que se va a implementar una nueva historia o cambio, se ejecuta este flujo:

### Paso 1: Actualizar `develop` y crear rama temporal

Nos aseguramos de partir desde la versión más reciente de `develop` y creamos un espacio aislado de trabajo.

```bash
git checkout develop
git pull origin develop
git checkout -b feature/nombre-de-la-historia
```

### Paso 2: Guardar cambios con commits claros

Se realizan commits pequeños y descriptivos usando prefijos estándar (`feat:`, `fix:`, `docs:`).

```bash
git add .
git commit -m "feat: agrega listado de órdenes con filtros"
```

### Paso 3: Subir la rama a GitHub

Se envía la rama temporal al repositorio remoto para su revisión.

```bash
git push -u origin feature/nombre-de-la-historia
```

### Paso 4: Crear y fusionar el Pull Request (PR)

1. En GitHub, hacer clic en **Compare & pull request**.
2. Verificar que la rama destino sea **`develop`** (`base: develop <- compare: feature/...`).
3. Revisar los archivos modificados en la pestaña _Files changed_.
4. Aprobar (si se trabaja en equipo) y hacer clic en **Merge pull request** > **Confirm merge**.

### Paso 5: Limpiar ramas temporales

Una vez fusionado el PR, eliminamos la rama temporal en GitHub (**Delete branch**) y actualizamos nuestro entorno local:

```bash
git checkout develop
git pull origin develop
git branch -d feature/nombre-de-la-historia
```

---

## 4. Paso a Producción (`develop` -> `main`)

Cuando un conjunto de funcionalidades en `develop` ha sido probado y es estable:

1. Se abre un Pull Request en GitHub con **base: `main`** y **compare: `develop`**.
2. Se revisan los cambios y se realiza el **Merge**.

---

---
