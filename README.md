# Sistema Concesionaria

Sistema web para una concesionaria de autos de Mar del Plata: catálogo público de vehículos y panel de administración para gestionar el stock, las fotos y las consultas de los clientes.

> **Estado del proyecto:** en desarrollo (Sprint 1: base técnica y autenticación). Todavía no hay una versión desplegada.

## Qué incluye (Etapa 1)

**Parte pública**
- Catálogo de vehículos con filtros por marca, modelo, precio, año y kilometraje.
- Ficha de cada vehículo con galería de fotos y URL amigable (slug).
- Formulario de consulta por vehículo y botón de contacto por WhatsApp.
- Sección "Quiénes somos" con la historia, los datos de contacto, los horarios y el mapa de Google.
- Sección de gestoría con datos y botones de contacto.

**Panel de administración**
- Inicio de sesión con roles (administrador y vendedor).
- Alta, edición y baja lógica de vehículos, con múltiples fotos y foto principal.
- Estados de venta (disponible, reservado, vendido) y publicación u ocultamiento del catálogo.
- Bandeja de consultas recibidas.
- Edición de la información del concesionario y de la gestoría.

Las decisiones de diseño (qué entra y qué queda afuera) están en la carpeta [`docs`](docs).

## Tecnologías

| Capa | Tecnologías |
|---|---|
| Backend | Java, Spring Boot, Spring Data JPA, Spring Security, JWT, Bean Validation, Lombok |
| Base de datos | MySQL |
| Frontend | A definir |
| Gestión | Scrum en Jira, historias de usuario con criterios de aceptación |

## Modelo de datos

```mermaid
erDiagram
    MARCA ||--o{ MODELO : tiene
    MODELO ||--o{ VEHICULO : clasifica
    VEHICULO ||--o{ FOTO_VEHICULO : tiene
    VEHICULO ||--o{ CONSULTA : recibe
    USUARIO ||--o{ VEHICULO : vende
    INFO_CONCESIONARIA
    INFO_GESTORIA
```

Entidades: `Marca`, `Modelo`, `Vehiculo`, `FotoVehiculo`, `Usuario`, `Consulta`, `InfoConcesionaria` e `InfoGestoria`.

## Gestión del proyecto

El trabajo se organiza con Scrum en Jira:
- 7 épicas: catálogo público, consultas, información del negocio, acceso y usuarios, gestión de vehículos, gestión de consultas y edición de información.
- 23 historias de usuario con criterios de aceptación y Story Points.
- Una rama por historia o tarea (`feature/SCRUM-21-login`) y commits con el código de Jira.

## Estructura del repositorio

```
sistema-concesionaria/
├── backend/    # API REST con Spring Boot (próximamente)
├── frontend/   # Interfaz web (próximamente)
└── docs/       # Documentación y decisiones de diseño
```

## Cómo ejecutarlo

Próximamente. Se va a documentar apenas el backend pueda arrancar.

## Hoja de ruta

- [x] Planificación: historias de usuario y modelo de datos
- [ ] Sprint 1: proyecto base, conexión a MySQL, entidades JPA, inicio de sesión y roles
- [ ] Sprint 2: gestión de vehículos y fotos
- [ ] Sprint 3: catálogo público
- [ ] Sprint 4: consultas e información del negocio
- [ ] Despliegue

## Autor

**Juan Martín De Siena**, estudiante de la Tecnicatura Universitaria en Programación (UTN, Facultad Regional Mar del Plata).
