@echo off
echo 🚀 Iniciando Sistema de Gestión de Funcionarios...
echo.

REM Verificar si Docker está instalado
docker --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Docker no está instalado. Por favor, instala Docker primero.
    exit /b 1
)

REM Verificar si Docker Compose está instalado
docker-compose --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Docker Compose no está instalado. Por favor, instala Docker Compose primero.
    exit /b 1
)

echo ✅ Docker está instalado
echo ✅ Docker Compose está instalado
echo.

REM Detener contenedores existentes
echo 🛑 Deteniendo contenedores existentes...
docker-compose down

REM Construir y levantar servicios
echo.
echo 🔨 Construyendo imágenes...
docker-compose build

echo.
echo 🚀 Levantando servicios...
docker-compose up -d

echo.
echo ⏳ Esperando que los servicios estén listos...
timeout /t 10 /nobreak >nul

echo.
echo ✅ Servicios iniciados correctamente!
echo.
echo 📍 Accede a las aplicaciones en:
echo    - Frontend: http://localhost:4200
echo    - Backend:  http://localhost:8080
echo    - PostgreSQL: localhost:5432
echo.
echo 📋 Para ver los logs en tiempo real:
echo    docker-compose logs -f
echo.
echo 🛑 Para detener los servicios:
echo    docker-compose down
echo.
pause
