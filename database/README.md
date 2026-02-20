# 📊 Scripts de Base de Datos

Esta carpeta contiene scripts SQL útiles para gestionar la base de datos.

## ⚠️ IMPORTANTE

**Normalmente NO necesitas ejecutar estos scripts manualmente.**

Spring Boot con Hibernate crea las tablas automáticamente cuando inicias la aplicación, gracias a:

```properties
spring.jpa.hibernate.ddl-auto=update
```

## 📝 Scripts Disponibles

### create-tables.sql

Script de creación manual de la tabla `funcionarios` con:

- Estructura completa de la tabla
- Constraints y validaciones
- Índices para mejorar rendimiento
- Datos de prueba (opcional)

**Cuándo usarlo:**

- Si deshabilitaste `ddl-auto` en producción
- Para entender mejor la estructura de la tabla
- Si prefieres control manual de la base de datos

**Cómo ejecutarlo:**

```bash
# Conectar a PostgreSQL
psql -U postgres -d funcionariosdb

# Ejecutar el script
\i database/create-tables.sql

# O en una línea
psql -U postgres -d funcionariosdb -f database/create-tables.sql
```

## 🔍 Comandos Útiles PostgreSQL

### Conectar a la base de datos

```bash
psql -U postgres -d funcionariosdb
```

### Ver tablas

```sql
\dt
```

### Ver estructura de una tabla

```sql
\d funcionarios
```

### Ver datos

```sql
SELECT * FROM funcionarios;
```

### Contar registros

```sql
SELECT COUNT(*) FROM funcionarios;
```

### Buscar por nombre

```sql
SELECT * FROM funcionarios
WHERE nombres ILIKE '%Juan%' OR apellidos ILIKE '%Juan%';
```

### Ver solo activos

```sql
SELECT * FROM funcionarios WHERE estado = true;
```

### Limpiar tabla (borrar todos los datos)

```sql
TRUNCATE TABLE funcionarios RESTART IDENTITY CASCADE;
```

### Eliminar tabla completamente

```sql
DROP TABLE funcionarios CASCADE;
```

## 🔄 Comportamiento de ddl-auto

| Valor         | Comportamiento                                            |
| ------------- | --------------------------------------------------------- |
| `none`        | No hace nada, debes crear las tablas manualmente          |
| `validate`    | Solo valida que la estructura coincida                    |
| `update`      | Crea o actualiza las tablas (recomendado para desarrollo) |
| `create`      | Crea las tablas al inicio, borrando datos previos         |
| `create-drop` | Crea al inicio y elimina al cerrar la app                 |

**Configuración actual:** `update` (crea automáticamente si no existe)

## 🚀 Flujo Normal de Desarrollo

1. **Primera vez:**

   ```bash
   # Crear base de datos
   createdb -U postgres funcionariosdb

   # Iniciar aplicación
   docker-compose up
   ```

2. **Hibernate crea la tabla automáticamente** al detectar la entidad `FuncionarioEntity.java`

3. **Verificar:**

   ```bash
   psql -U postgres -d funcionariosdb -c "\dt"
   ```

4. **Usar la aplicación** - La tabla ya está lista

## 💡 Consejos de Producción

En producción, es mejor:

1. Deshabilitar `ddl-auto`:

   ```properties
   spring.jpa.hibernate.ddl-auto=validate
   ```

2. Usar herramientas de migración como:
   - **Flyway** (recomendado)
   - **Liquibase**

3. Tener scripts SQL versionados

4. Hacer backups regulares

## 📚 Más Información

- [Hibernate DDL Auto Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/howto.html#howto.data-initialization.using-hibernate)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [Flyway Migrations](https://flywaydb.org/)

---

**¿Problemas?** Consulta [POSTGRES-SETUP.md](../POSTGRES-SETUP.md)
