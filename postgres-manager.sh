#!/bin/bash

# Script de ayuda para gestionar PostgreSQL local

echo "🗄️  Gestor de PostgreSQL Local - Sistema de Funcionarios"
echo "=========================================================="
echo ""

# Función para verificar si PostgreSQL está corriendo
check_postgres() {
    if pg_isready -q; then
        echo "✅ PostgreSQL está corriendo"
        return 0
    else
        echo "❌ PostgreSQL NO está corriendo"
        return 1
    fi
}

# Función para iniciar PostgreSQL
start_postgres() {
    echo "🚀 Iniciando PostgreSQL..."
    
    # Detectar sistema operativo
    if [[ "$OSTYPE" == "darwin"* ]]; then
        # macOS
        if command -v brew &> /dev/null; then
            brew services start postgresql@16 || brew services start postgresql
        else
            pg_ctl -D /usr/local/var/postgresql start
        fi
    elif [[ "$OSTYPE" == "linux-gnu"* ]]; then
        # Linux
        sudo systemctl start postgresql
    fi
    
    sleep 2
    if check_postgres; then
        echo "✅ PostgreSQL iniciado correctamente"
    else
        echo "❌ Error al iniciar PostgreSQL"
    fi
}

# Función para detener PostgreSQL
stop_postgres() {
    echo "🛑 Deteniendo PostgreSQL..."
    
    if [[ "$OSTYPE" == "darwin"* ]]; then
        # macOS
        if command -v brew &> /dev/null; then
            brew services stop postgresql@16 || brew services stop postgresql
        else
            pg_ctl -D /usr/local/var/postgresql stop
        fi
    elif [[ "$OSTYPE" == "linux-gnu"* ]]; then
        # Linux
        sudo systemctl stop postgresql
    fi
    
    echo "✅ PostgreSQL detenido"
}

# Función para crear la base de datos
create_database() {
    echo "📦 Creando base de datos 'funcionariosdb'..."
    
    if createdb -U postgres funcionariosdb 2>/dev/null; then
        echo "✅ Base de datos creada correctamente"
    else
        echo "⚠️  La base de datos ya existe o hubo un error"
        echo "Intentando verificar..."
        psql -U postgres -lqt | cut -d \| -f 1 | grep -qw funcionariosdb && echo "✅ La base de datos existe"
    fi
}

# Función para eliminar la base de datos
drop_database() {
    echo "🗑️  ¿Estás seguro de eliminar la base de datos 'funcionariosdb'?"
    echo "⚠️  Se perderán TODOS los datos!"
    read -p "Escribe 'SI' para confirmar: " confirm
    
    if [ "$confirm" = "SI" ]; then
        dropdb -U postgres funcionariosdb
        echo "✅ Base de datos eliminada"
    else
        echo "❌ Operación cancelada"
    fi
}

# Función para conectar a la base de datos
connect_database() {
    echo "🔌 Conectando a la base de datos..."
    psql -U postgres -d funcionariosdb
}

# Función para ver el estado
status() {
    echo "📊 Estado del Sistema:"
    echo ""
    
    # Verificar PostgreSQL
    if check_postgres; then
        echo ""
        
        # Verificar base de datos
        if psql -U postgres -lqt | cut -d \| -f 1 | grep -qw funcionariosdb; then
            echo "✅ Base de datos 'funcionariosdb' existe"
            
            # Contar registros
            COUNT=$(psql -U postgres -d funcionariosdb -t -c "SELECT COUNT(*) FROM funcionarios;" 2>/dev/null | xargs)
            if [ ! -z "$COUNT" ]; then
                echo "📈 Funcionarios registrados: $COUNT"
            else
                echo "📊 Tabla 'funcionarios' no existe aún (se creará al iniciar la API)"
            fi
        else
            echo "❌ Base de datos 'funcionariosdb' NO existe"
        fi
        
        echo ""
        
        # Verificar Docker
        if docker ps --format '{{.Names}}' | grep -q funcionarios; then
            echo "🐳 Contenedores Docker activos:"
            docker ps --filter "name=funcionarios" --format "   - {{.Names}} ({{.Status}})"
        else
            echo "⚪ No hay contenedores Docker activos"
        fi
    fi
}

# Función para hacer backup
backup() {
    BACKUP_FILE="backup_funcionarios_$(date +%Y%m%d_%H%M%S).sql"
    echo "💾 Creando backup en: $BACKUP_FILE"
    
    pg_dump -U postgres funcionariosdb > "$BACKUP_FILE"
    
    if [ $? -eq 0 ]; then
        echo "✅ Backup creado correctamente: $BACKUP_FILE"
    else
        echo "❌ Error al crear backup"
    fi
}

# Función para restaurar backup
restore() {
    echo "📥 Archivos de backup disponibles:"
    ls -1 backup_funcionarios_*.sql 2>/dev/null
    echo ""
    read -p "Ingresa el nombre del archivo a restaurar: " backup_file
    
    if [ -f "$backup_file" ]; then
        echo "⚠️  Esto eliminará los datos actuales"
        read -p "¿Continuar? (s/n): " confirm
        
        if [[ "$confirm" =~ ^[sS]$ ]]; then
            dropdb -U postgres funcionariosdb 2>/dev/null
            createdb -U postgres funcionariosdb
            psql -U postgres funcionariosdb < "$backup_file"
            echo "✅ Backup restaurado"
        fi
    else
        echo "❌ Archivo no encontrado"
    fi
}

# Menú principal
show_menu() {
    echo ""
    echo "Opciones disponibles:"
    echo "  1) Ver estado"
    echo "  2) Iniciar PostgreSQL"
    echo "  3) Detener PostgreSQL"
    echo "  4) Crear base de datos"
    echo "  5) Eliminar base de datos"
    echo "  6) Conectar a la base de datos"
    echo "  7) Hacer backup"
    echo "  8) Restaurar backup"
    echo "  9) Salir"
    echo ""
}

# Loop principal
while true; do
    show_menu
    read -p "Selecciona una opción: " option
    echo ""
    
    case $option in
        1) status ;;
        2) start_postgres ;;
        3) stop_postgres ;;
        4) create_database ;;
        5) drop_database ;;
        6) connect_database ;;
        7) backup ;;
        8) restore ;;
        9) echo "👋 ¡Hasta luego!"; exit 0 ;;
        *) echo "❌ Opción inválida" ;;
    esac
    
    echo ""
    read -p "Presiona ENTER para continuar..."
done
