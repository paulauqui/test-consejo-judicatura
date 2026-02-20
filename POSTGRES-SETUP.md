# Configuración de PostgreSQL Local

Este proyecto usa tu instalación local de PostgreSQL en lugar de un contenedor Docker.

## 📋 Requisitos Previos

- PostgreSQL 12 o superior instalado en tu máquina
- PostgreSQL corriendo en el puerto por defecto (5432)

## 🚀 Configuración Inicial

### 1. Verificar que PostgreSQL está instalado

```bash
# Ver versión de PostgreSQL
psql --version

# O en macOS
postgres --version
```

### 2. Iniciar PostgreSQL

**macOS:**

```bash
# Si usas Homebrew
brew services start postgresql@16

# O manualmente
pg_ctl -D /usr/local/var/postgresql@16 start
```

**Linux:**

```bash
# Ubuntu/Debian
sudo systemctl start postgresql

# Verificar estado
sudo systemctl status postgresql
```

**Windows:**
PostgreSQL debería iniciarse automáticamente como servicio. Si no:

- Abre "Servicios" (services.msc)
- Busca "PostgreSQL"
- Click derecho → Iniciar

### 3. Crear la base de datos

```bash
# Conectarse a PostgreSQL
psql -U postgres

# Dentro de psql, crear la base de datos
CREATE DATABASE funcionariosdb;

# Verificar que se creó
\l

# Salir
\q
```

O con un solo comando:

```bash
createdb -U postgres funcionariosdb
```

### 4. Verificar la conexión

```bash
# Conectarse a la base de datos
psql -U postgres -d funcionariosdb

# Si funciona, verás el prompt:
# funcionariosdb=#

# Salir
\q
```

## 🔧 Configuración de usuario y contraseña

Por defecto, el proyecto usa:

- **Usuario:** `postgres`
- **Contraseña:** `postgres`
- **Puerto:** `5432`
- **Base de datos:** `funcionariosdb`

### Cambiar la contraseña de postgres (si es necesario)

```bash
# Conectarse a PostgreSQL
psql -U postgres

# Cambiar contraseña
ALTER USER postgres WITH PASSWORD 'postgres';

# Salir
\q
```

### Si usas otra configuración

Edita las variables de entorno en `docker-compose.yml`:

```yaml
environment:
  SPRING_DATASOURCE_URL: jdbc:postgresql://host.docker.internal:5432/TU_BASE_DE_DATOS
  SPRING_DATASOURCE_USERNAME: TU_USUARIO
  SPRING_DATASOURCE_PASSWORD: TU_CONTRASEÑA
```

## 🐳 Usar con Docker

Una vez que PostgreSQL esté configurado:

```bash
# Ejecutar el script de inicio
./docker-start.sh

# O manualmente
docker-compose up --build
```

## ✅ Verificar la configuración

Después de iniciar Docker, puedes verificar que el backend se conectó correctamente:

```bash
# Ver logs del backend
docker-compose logs api

# Busca líneas como:
# "HikariPool-1 - Start completed"
# "Started ApiApplication in X seconds"
```

## 🗄️ Acceso directo a PostgreSQL

Puedes conectarte directamente a tu base de datos local mientras Docker está corriendo:

```bash
# Desde terminal
psql -U postgres -d funcionariosdb

# Ver tablas creadas por Hibernate
\dt

# Ver datos de funcionarios
SELECT * FROM funcionarios;
```

O usa herramientas GUI como:

- **pgAdmin** (https://www.pgadmin.org/)
- **DBeaver** (https://dbeaver.io/)
- **DataGrip** (https://www.jetbrains.com/datagrip/)
- **TablePlus** (https://tableplus.com/)

Configuración de conexión:

- Host: `localhost`
- Port: `5432`
- Database: `funcionariosdb`
- User: `postgres`
- Password: `postgres`

## 🐛 Solución de Problemas

### Error: "could not connect to server"

PostgreSQL no está corriendo. Inícialo:

```bash
# macOS
brew services start postgresql@16

# Linux
sudo systemctl start postgresql

# Windows
# Inicia el servicio desde services.msc
```

### Error: "database does not exist"

Crea la base de datos:

```bash
createdb -U postgres funcionariosdb
```

### Error: "password authentication failed"

La contraseña no es correcta. Restablécela:

```bash
psql -U postgres
ALTER USER postgres WITH PASSWORD 'postgres';
\q
```

### Error: "port 5432 already in use"

Ya tienes PostgreSQL corriendo (¡esto es bueno!). Solo asegúrate de que la base de datos `funcionariosdb` existe.

### El backend no se conecta desde Docker

Verifica que `host.docker.internal` funcione:

```bash
# En Linux, puede que necesites agregar esta línea a docker-compose.yml
extra_hosts:
  - "host.docker.internal:host-gateway"
```

Si estás en Linux y no funciona, prueba usar tu IP local:

```bash
# Obtener tu IP
ifconfig | grep "inet "

# Usar esa IP en docker-compose.yml en lugar de host.docker.internal
SPRING_DATASOURCE_URL: jdbc:postgresql://192.168.1.XXX:5432/funcionariosdb
```

## 📚 Recursos Adicionales

- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [PostgreSQL Cheat Sheet](https://www.postgresqltutorial.com/postgresql-cheat-sheet/)
- [psql Commands](https://www.postgresql.org/docs/current/app-psql.html)

---

¿Problemas? Consulta el [README.md](README.md) o [DOCKER.md](DOCKER.md)
