# 🐳 Guía Docker - Desarrollo con Hot Reload

Esta guía explica cómo usar Docker para desarrollar el sistema con recarga automática de cambios.

## 🎯 Ventajas del modo desarrollo con Docker

✅ **No necesitas instalar Java, Maven, Node.js** - Todo está en contenedores  
✅ **Hot-reload automático** - Los cambios se reflejan inmediatamente  
✅ **PostgreSQL incluido** - Base de datos lista para usar  
✅ **Ambiente consistente** - Funciona igual en todos los sistemas operativos  
✅ **Fácil de iniciar** - Un solo comando levanta todo

## 🚀 Inicio Rápido

### Opción 1: Script automático

**Linux/Mac:**

```bash
./start-docker.sh
```

**Windows:**

```bash
start-docker.bat
```

### Opción 2: Comando directo

```bash
docker-compose up --build
```

## 📝 Cómo funciona el Hot Reload

### Backend (Spring Boot)

- **Spring Boot DevTools** detecta cambios en archivos `.java`
- Los cambios se recargan automáticamente (sin necesidad de reiniciar)
- El código fuente está montado como volumen: `./Api/src:/app/src`

**Ejemplo de flujo:**

1. Editas `Funcionario.java`
2. Guardas el archivo
3. Spring Boot DevTools detecta el cambio
4. La aplicación se recarga automáticamente
5. El cambio está disponible en segundos

### Frontend (Angular)

- **Angular Dev Server** con polling activado
- Detecta cambios en archivos `.ts`, `.html`, `.css`
- Recarga automática del navegador
- Código fuente montado: `./Web/src:/app/src`

**Ejemplo de flujo:**

1. Editas `funcionario-list.component.ts`
2. Guardas el archivo
3. Angular CLI detecta el cambio
4. Recompila el código
5. El navegador se recarga automáticamente

## 🛠️ Comandos útiles

### Ver logs en tiempo real

```bash
# Todos los servicios
docker-compose logs -f

# Solo backend
docker-compose logs -f api

# Solo frontend
docker-compose logs -f web

# Solo base de datos
docker-compose logs -f db
```

### Reiniciar un servicio específico

```bash
# Reiniciar backend
docker-compose restart api

# Reiniciar frontend
docker-compose restart web
```

### Acceder a un contenedor

```bash
# Backend
docker-compose exec api bash

# Frontend
docker-compose exec web sh

# Base de datos
docker-compose exec db psql -U postgres -d funcionariosdb
```

### Limpiar y reconstruir

```bash
# Detener todo
docker-compose down

# Detener y eliminar volúmenes (limpia BD)
docker-compose down -v

# Reconstruir imágenes
docker-compose build --no-cache

# Levantar de nuevo
docker-compose up -d
```

## 🐛 Debugging

### Backend - Debug Remoto (Puerto 5005)

**IntelliJ IDEA:**

1. Run → Edit Configurations...
2. Click en "+" → Remote JVM Debug
3. Name: `Docker Backend Debug`
4. Host: `localhost`
5. Port: `5005`
6. Click en "OK"
7. Coloca breakpoints en tu código
8. Click en Debug (icono de bug)

**VS Code:**

Crea/edita `.vscode/launch.json`:

```json
{
  "version": "0.2.0",
  "configurations": [
    {
      "type": "java",
      "name": "Attach to Docker Backend",
      "request": "attach",
      "hostName": "localhost",
      "port": 5005
    }
  ]
}
```

### Frontend - DevTools del navegador

El frontend usa el dev server normal de Angular, así que puedes usar las DevTools del navegador como siempre:

- Chrome DevTools (F12)
- Angular DevTools extension
- Redux DevTools si lo usas

## 🔧 Solución de problemas

### El backend no inicia

```bash
# Ver logs detallados
docker-compose logs api

# Verificar que PostgreSQL esté listo
docker-compose ps

# Reiniciar solo el backend
docker-compose restart api
```

### El frontend no recarga los cambios

```bash
# Verificar que el volumen esté montado correctamente
docker-compose exec web ls -la /app/src

# Reiniciar frontend
docker-compose restart web

# Si persiste, reconstruir la imagen
docker-compose up --build web
```

### PostgreSQL tiene problemas

```bash
# Ver logs de la BD
docker-compose logs db

# Conectar directamente a PostgreSQL
docker-compose exec db psql -U postgres -d funcionariosdb

# Listar tablas
\dt

# Ver datos de funcionarios
SELECT * FROM funcionarios;

# Salir
\q
```

### Puertos ya en uso

Si tienes error tipo "port is already allocated":

```bash
# Ver qué proceso usa el puerto 8080
lsof -i :8080  # Mac/Linux
netstat -ano | findstr :8080  # Windows

# Cambiar puertos en docker-compose.yml
# Edita la sección ports: por ejemplo "8081:8080"
```

### Limpiar todo y empezar de cero

```bash
# Detener y eliminar todo
docker-compose down -v

# Eliminar imágenes
docker rmi test-consejo-judicatura_api test-consejo-judicatura_web

# Limpiar cache de Docker
docker system prune -a

# Reconstruir todo
docker-compose up --build
```

## 📊 Monitoreo de recursos

### Ver uso de recursos

```bash
# Ver estadísticas de contenedores
docker stats

# Solo los del proyecto
docker stats funcionarios-api funcionarios-web funcionarios-db
```

### Optimización

Si los contenedores consumen muchos recursos:

1. **Aumentar memoria asignada a Docker Desktop** (si usas Mac/Windows)
2. **Limitar recursos en docker-compose.yml:**

```yaml
services:
  api:
    # ... otras configuraciones
    deploy:
      resources:
        limits:
          cpus: "1.0"
          memory: 1G
```

## 🔐 Acceso a la Base de Datos

### Desde tu máquina (fuera de Docker)

```bash
# Usando psql
psql -h localhost -p 5432 -U postgres -d funcionariosdb

# Usando DBeaver, DataGrip, pgAdmin, etc.
Host: localhost
Port: 5432
Database: funcionariosdb
User: postgres
Password: postgres
```

### Desde el contenedor del backend

El backend se conecta automáticamente usando el hostname `db` (nombre del servicio en docker-compose.yml):

```
jdbc:postgresql://db:5432/funcionariosdb
```

## 🎓 Tips y mejores prácticas

1. **Mantén Docker Desktop actualizado**
2. **Asigna suficiente memoria a Docker** (mínimo 4GB recomendado)
3. **Usa `docker-compose logs -f`** para ver los cambios en tiempo real
4. **No edites archivos desde dentro del contenedor** - siempre edita en tu máquina
5. **Usa `.dockerignore`** para evitar copiar archivos innecesarios
6. **Haz commit del código regularmente** - Docker no hace backup
7. **Para producción usa otros Dockerfiles** - estos son solo para desarrollo

## 📚 Recursos adicionales

- [Docker Documentation](https://docs.docker.com/)
- [Docker Compose Documentation](https://docs.docker.com/compose/)
- [Spring Boot DevTools](https://docs.spring.io/spring-boot/docs/current/reference/html/using.html#using.devtools)
- [Angular CLI](https://angular.io/cli)

---

¿Problemas? Abre un issue o consulta la documentación principal en el [README.md](README.md)
