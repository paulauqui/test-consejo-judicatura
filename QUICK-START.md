# 🚀 Inicio Rápido - Docker con PostgreSQL Local

Este proyecto usa Docker para Backend y Frontend, pero **PostgreSQL corre en tu máquina local**.

## ⚡ Pasos para iniciar

### 1. Preparar PostgreSQL Local

```bash
# Verificar que PostgreSQL está corriendo
pg_isready

# Si no está corriendo, iniciarlo:
# macOS:
brew services start postgresql@16

# Linux:
sudo systemctl start postgresql
```

### 2. Crear la base de datos

```bash
# Opción rápida:
createdb -U postgres funcionariosdb

# O usa el script de ayuda:
./postgres-manager.sh
# Selecciona opción 4 (Crear base de datos)
```

### 3. Iniciar Docker

```bash
# Opción 1: Script automático (verifica PostgreSQL)
./docker-start.sh

# Opción 2: Comando directo
docker-compose up --build
```

### 4. Acceder a las aplicaciones

- **Frontend**: http://localhost:4200
- **Backend**: http://localhost:8080
- **PostgreSQL**: localhost:5432 (tu máquina local)

## 🛠️ Scripts útiles

### Gestión de PostgreSQL

```bash
./postgres-manager.sh
```

Menú interactivo para:

- Ver estado
- Iniciar/Detener PostgreSQL
- Crear/Eliminar base de datos
- Hacer backups
- Conectar a la base de datos

### Logs de Docker

```bash
# Ver todos los logs
docker-compose logs -f

# Solo backend
docker-compose logs -f api

# Solo frontend
docker-compose logs -f web
```

### Detener servicios

```bash
docker-compose down
```

## 📚 Más información

- **Configuración completa de PostgreSQL**: [POSTGRES-SETUP.md](POSTGRES-SETUP.md)
- **Guía detallada de Docker**: [DOCKER.md](DOCKER.md)
- **Documentación general**: [README.md](README.md)

## 🐛 Problemas comunes

### "Could not connect to database"

PostgreSQL no está corriendo. Inicia el servicio:

```bash
# macOS
brew services start postgresql@16

# Linux
sudo systemctl start postgresql
```

### "Database does not exist"

Crea la base de datos:

```bash
createdb -U postgres funcionariosdb
```

### Backend no conecta desde Docker

En Linux, asegúrate de que `host.docker.internal` funcione. Ya está configurado en `docker-compose.yml`.

## 💡 ¿Por qué PostgreSQL local?

- ✅ Datos persistentes fuera de Docker
- ✅ Fácil acceso con herramientas GUI
- ✅ Mejor rendimiento
- ✅ Usa tu configuración existente
- ✅ Backups más simples

---

**¿Listo?** Ejecuta: `./docker-start.sh` 🚀
