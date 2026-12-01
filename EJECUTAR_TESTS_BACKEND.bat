@echo off
title DSY1105 - Tests Backend

echo ==========================================
echo        DSY1105 - TESTS BACKEND
echo ==========================================
echo.

cd /d "%~dp0backend"

echo Buscando Java 21 o superior...
echo.

call "%~dp0BUSCAR_JAVA.bat"

if not defined JAVA_HOME (
    echo ERROR: No se encontro Java 21 o superior.
    echo ^(El backend funciona con Java 21 y 25^)
    echo.
    pause
    exit /b 1
)

set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Java utilizado:
java -version

echo.
echo Ejecutando tests del backend...
echo.

call ".\mvnw.cmd" clean test

echo.
echo ==========================================
echo        FIN DE LOS TESTS
echo ==========================================
echo.
pause
