@echo off
title DSY1105 - Backend Spring Boot

echo ==========================================
echo       DSY1105 - BACKEND SPRING BOOT
echo ==========================================
echo.

cd /d "%~dp0backend"

if not exist "src\main\resources\application-local.properties" (
    echo ERROR:
    echo Falta application-local.properties
    echo.
    echo Copia el archivo privado dentro de:
    echo backend\src\main\resources
    echo.
    pause
    exit /b 1
)

echo Buscando Java 21 o superior...
echo.

call "%~dp0BUSCAR_JAVA.bat"

if not defined JAVA_HOME (
    echo ==========================================
    echo ERROR: NO SE ENCONTRO JAVA 21 O SUPERIOR
    echo ==========================================
    echo.
    echo Este backend funciona con Java 21 o superior
    echo ^(probado con Java 21 y Java 25^).
    echo Instala o selecciona uno y vuelve a ejecutar
    echo este archivo.
    echo.
    pause
    exit /b 1
)

set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Java encontrado:
echo %JAVA_HOME%
echo.
java -version

echo.
echo ==========================================
echo Iniciando backend...
echo ==========================================
echo.
echo Cuando aparezca:
echo Started BackendApplicationKt
echo.
echo el backend estara disponible en:
echo http://localhost:8080/eventos
echo.

call ".\mvnw.cmd" spring-boot:run

echo.
echo El backend se detuvo.
pause
