#!/bin/bash

echo "🚀 Iniciando Sistema de Gestión de Funcionarios..."
echo ""

# Verificar si Docker está instalado
if ! command -v docker &> /dev/null; then
    echo "❌ Docker no está instalado. Por favor, instala Docker primero."
    exit 1
fi

# Verificar si Docker Compose está instalado
if ! command -v docker-compose &> /dev/null; then
    echo "❌ Docker Compose no está instalado. Por favor, instala Docker Compose primero."
    exit 1
fi

echo "✅ Docker está instalado"
echo "✅ Docker Compose está instalado"
echo ""

# Detener contenedores existentes
echo "🛑 Deteniendo contenedores existentes..."
docker-compose down

# Construir y levantar servicios
echo ""
echo "🔨 Construyendo imágenes..."
docker-compose build

echo ""
echo "🚀 Levantando servicios..."
docker-compose up -d

echo ""
echo "⏳ Esperando que los servicios estén listos..."
sleep 10

echo ""
echo "✅ Servicios iniciados correctamente!"
echo ""
echo "📍 Accede a las aplicaciones en:"
echo "   - Frontend: http://localhost:4200"
echo "   - Backend:  http://localhost:8080"
echo "   - PostgreSQL: localhost:5432"
echo ""
echo "📋 Para ver los logs en tiempo real:"
echo "   docker-compose logs -f"
echo ""
echo "🛑 Para detener los servicios:"
echo "   docker-compose down"
echo ""
