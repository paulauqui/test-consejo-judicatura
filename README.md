# Sistema de Gestión de Funcionarios - Full Stack

Solución full-stack completa con arquitectura DDD (Domain-Driven Design) para la gestión de funcionarios del Consejo de la Judicatura.

## ⚡ Inicio Rápido

**¿Primera vez?** Lee el [Quick Start Guide](QUICK-START.md) para configurar todo en minutos.

```bash
# 1. Crear base de datos PostgreSQL local
createdb -U postgres funcionariosdb

# 2. Iniciar con Docker (hot-reload incluido)
./docker-start.sh
```

**Accede a:**

- Frontend: http://localhost:4200
- Backend: http://localhost:8080

## 🏗️ Arquitectura

### Backend (/Api) - Spring Boot 3.4 + Java 21

- **Capa de Dominio**: Modelos de negocio puros sin anotaciones de frameworks
- **Capa de Aplicación**: Servicios, DTOs y casos de uso
- **Capa de Infraestructura**: Repositorios JPA, Controllers REST, manejo de excepciones
- **Base de Datos**: PostgreSQL local (H2 para pruebas sin Docker)

### Frontend (/Web) - Angular 18+

- **Standalone Components**: Sin módulos NgModule
- **Signals**: Manejo de estado reactivo moderno
- **Inject()**: Inyección de dependencias sin constructores
- **Arquitectura DDD**: Organización por core, features y shared

## 📋 Requisitos Previos

### Para Docker (Recomendado)

- Docker 20.10+
- Docker Compose 2.0+
- **PostgreSQL instalado y corriendo localmente**

### Para desarrollo sin Docker

### Backend

- Java 21 o superior
- Maven 3.8+

### Frontend

- Node.js 18+
- npm 9+

## 🚀 Instalación y Ejecución

### Backend

```bash
# Navegar a la carpeta Api
cd Api

# Compilar el proyecto
mvn clean install

# Ejecutar la aplicación
mvn spring-boot:run
```

La API estará disponible en: `http://localhost:8080`
Consola H2 disponible en: `http://localhost:8080/h2-console`

**Credenciales H2:**

- JDBC URL: `jdbc:h2:mem:funcionariosdb`
- Usuario: `sa`
- Password: (vacío)

### Frontend

```bash
# Navegar a la carpeta Web
cd Web

# Instalar dependencias
npm install

# Ejecutar servidor de desarrollo
npm start
```

La aplicación web estará disponible en: `http://localhost:4200`

## 🐳 Ejecución con Docker (Recomendado)

La forma más rápida y sencilla de ejecutar el proyecto completo con hot-reload automático.

### ⚠️ Requisitos Previos

- Docker 20.10+
- Docker Compose 2.0+
- **PostgreSQL instalado y corriendo localmente** en puerto 5432
- Base de datos `funcionariosdb` creada

### 📝 Configuración PostgreSQL Local

Este proyecto usa tu instalación **local de PostgreSQL** (no una imagen Docker).

**Crear la base de datos:**

```bash
# Opción 1: Comando directo
createdb -U postgres funcionariosdb

# Opción 2: Desde psql
psql -U postgres
CREATE DATABASE funcionariosdb;
\q
```

Para guía completa de configuración, consulta [POSTGRES-SETUP.md](POSTGRES-SETUP.md)

### 🚀 Inicio Rápido con Scripts

**Linux/Mac:**

```bash
./docker-start.sh
```

El script verificará que PostgreSQL esté corriendo antes de iniciar.

O manualmente:

```bash
# Desde la raíz del proyecto
docker-compose up --build
```

Esto levantará:

- **Backend API** en puerto `8080` (con hot-reload)
- **Frontend Web** en puerto `4200` (con hot-reload)
- Se conectará a tu **PostgreSQL local** en puerto `5432`

### 🔥 Características en modo desarrollo:

✅ **Hot-reload automático** en Backend (Spring Boot DevTools)  
✅ **Hot-reload automático** en Frontend (Angular dev server)  
✅ **Volúmenes montados** - Los cambios en el código se reflejan inmediatamente  
✅ **Debug remoto** disponible en puerto `5005` para el backend  
✅ **Usa tu PostgreSQL local** - Datos persistentes fuera de Docker  
✅ **No necesitas instalar Java, Maven o Node.js**

### 📖 Documentación completa

- [DOCKER.md](DOCKER.md) - Guía detallada Docker, troubleshooting y mejores prácticas
- [POSTGRES-SETUP.md](POSTGRES-SETUP.md) - Configuración de PostgreSQL local

### Comandos útiles Docker:

```bash
# Iniciar servicios en modo detached
docker-compose up -d

# Ver logs en tiempo real
docker-compose logs -f

# Ver logs de un servicio específico
docker-compose logs -f api
docker-compose logs -f web

# Detener servicios
docker-compose down

# Reconstruir imágenes
docker-compose up --build

# Ejecutar comandos en el contenedor del backend
docker-compose exec api bash

# Ejecutar comandos en el contenedor del frontend
docker-compose exec web sh
```

### Acceso a los servicios:

- **Frontend**: http://localhost:4200
- **Backend API**: http://localhost:8080
- **PostgreSQL**: localhost:5432 (tu máquina local - NO en Docker)
  - Database: `funcionariosdb`
  - Usuario: `postgres`
  - Password: `postgres`

**Nota:** PostgreSQL corre en tu máquina local, no en un contenedor Docker. Los contenedores Docker se conectan a tu PostgreSQL local usando `host.docker.internal`.

### Depuración remota (Backend):

Puedes conectar tu IDE al puerto `5005` para debugging remoto del backend.

**IntelliJ IDEA:**

1. Run → Edit Configurations
2. Add New Configuration → Remote JVM Debug
3. Host: `localhost`, Port: `5005`

**VS Code:**
Agregar a `.vscode/launch.json`:

```json
{
  "type": "java",
  "name": "Attach to Docker",
  "request": "attach",
  "hostName": "localhost",
  "port": 5005
}
```

## �📡 Endpoints de la API

| Método | Endpoint                                            | Descripción                    |
| ------ | --------------------------------------------------- | ------------------------------ |
| GET    | `/api/funcionarios`                                 | Obtener todos los funcionarios |
| GET    | `/api/funcionarios/{id}`                            | Obtener funcionario por ID     |
| GET    | `/api/funcionarios/cedula/{cedula}`                 | Obtener funcionario por cédula |
| GET    | `/api/funcionarios/search?q={term}`                 | Buscar funcionarios            |
| GET    | `/api/funcionarios/estado/{estado}`                 | Filtrar por estado             |
| POST   | `/api/funcionarios`                                 | Crear nuevo funcionario        |
| PUT    | `/api/funcionarios/{id}`                            | Actualizar funcionario         |
| PATCH  | `/api/funcionarios/{id}/estado?estado={true/false}` | Cambiar estado                 |
| DELETE | `/api/funcionarios/{id}`                            | Eliminar funcionario           |

## 🎯 Funcionalidades

### Backend

✅ CRUD completo de funcionarios  
✅ Validaciones de negocio en capa de dominio  
✅ Separación entre modelo de dominio y entidad de persistencia  
✅ Manejo global de excepciones  
✅ DTOs para transferencia de datos  
✅ Búsqueda por nombres/apellidos  
✅ Filtrado por estado

### Frontend

✅ Lista de funcionarios con buscador  
✅ Formulario reactivo con validaciones  
✅ Crear y editar funcionarios  
✅ Activar/Desactivar estado  
✅ Eliminar funcionarios  
✅ Filtros por estado (Todos/Activos/Inactivos)  
✅ Diseño responsivo  
✅ Mensajes de éxito y error

## 🗂️ Estructura de Carpetas

### Backend

```
Api/
├── src/main/java/com/consejojudicatura/
│   ├── domain/
│   │   ├── model/              # Modelos de dominio puros
│   │   └── repository/         # Interfaces de repositorio
│   ├── application/
│   │   ├── dto/                # Data Transfer Objects
│   │   └── service/            # Servicios de aplicación
│   └── infrastructure/
│       ├── persistence/        # Implementación JPA
│       ├── rest/               # Controllers REST
│       └── exception/          # Manejo de excepciones
└── src/main/resources/
    └── application.properties  # Configuración
```

### Frontend

```
Web/
└── src/app/
    ├── core/
    │   └── models/             # Modelos/interfaces de dominio
    ├── features/
    │   └── funcionario/        # Componentes de funcionalidad
    └── shared/
        ├── services/           # Servicios compartidos
        └── infrastructure/     # Implementaciones de infraestructura
```

## 🛠️ Tecnologías Utilizadas

### Backend

- Spring Boot 3.4.1
- Java 21
- Spring Data JPA
- H2 Database / PostgreSQL
- Maven
- Lombok

### Frontend

- Angular 18+
- TypeScript 5.5
- RxJS 7.8
- Standalone Components
- Signals API
- CSS puro (sin frameworks)

## 🔐 Validaciones

### Campos del Funcionario

- **Cédula**: Requerida, exactamente 10 caracteres numéricos, única
- **Nombres**: Requeridos, máximo 150 caracteres
- **Apellidos**: Requeridos, máximo 150 caracteres
- **Cargo**: Requerido, máximo 100 caracteres
- **Estado**: Requerido, valor booleano

## 📝 Notas Técnicas

### Backend - DDD Puro

- El modelo de dominio (`Funcionario.java`) NO tiene anotaciones JPA
- La entidad de persistencia (`FuncionarioEntity.java`) está en la capa de infraestructura
- El mapper (`FuncionarioMapper.java`) traduce entre dominio y persistencia
- Las reglas de negocio están en el modelo de dominio

### Frontend - Modernidad Angular

- Uso de `inject()` en lugar de inyección por constructor
- `signal()` para estado mutable reactivo
- `computed()` para valores derivados automáticos
- Control flow syntax (`@if`, `@for`) en lugar de directivas estructurales
- Standalone components sin `NgModule`

## 🌐 Configuración de CORS

El backend está configurado para aceptar peticiones desde `http://localhost:4200`.
Para cambiar esto, modificar application.properties:

```properties
spring.web.cors.allowed-origins=http://localhost:4200
```

## 📦 Compilación para Producción

### Backend

```bash
cd Api
mvn clean package
java -jar target/funcionarios-api-1.0.0.jar
```

### Frontend

```bash
cd Web
npm run build
# Los archivos estarán en dist/funcionarios-web
```

## 🐛 Solución de Problemas

### Backend no inicia

- Verificar que Java 21 esté instalado: `java -version`
- Verificar que el puerto 8080 no esté en uso
- Revisar logs en la consola

### Frontend no carga datos

- Verificar que el backend esté corriendo en puerto 8080
- Verificar CORS en `application.properties`
- Revisar consola del navegador (F12) para errores

### Errores de compilación Frontend

- Eliminar `node_modules` y ejecutar `npm install` nuevamente
- Verificar versión de Node.js: `node -v` (debe ser 18+)

## 👨‍💻 Autor

Sistema desarrollado con arquitectura DDD estricta siguiendo las mejores prácticas de ingeniería de software.

---

**Versión**: 1.0.0  
**Licencia**: MIT
