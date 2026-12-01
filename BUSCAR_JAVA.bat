@echo off
rem Busca un JDK de version 21 o superior (21, 25, ...) y deja JAVA_HOME apuntando a el.
rem Orden: 1) JAVA_HOME actual, 2) carpeta .jdks, 3) el JDK que trae Android Studio,
rem        4) instalaciones habituales (Java, Microsoft, Eclipse Adoptium).
rem Si no encuentra ninguno, deja JAVA_HOME vacio.
setlocal enabledelayedexpansion
set "ENCONTRADO="

call :probar "%JAVA_HOME%"
if defined ENCONTRADO goto :fin

for /d %%D in ("%USERPROFILE%\.jdks\*") do (
    if not defined ENCONTRADO call :probar "%%~fD"
)
for /d %%D in ("%ProgramFiles%\Android\Android Studio*") do (
    if not defined ENCONTRADO call :probar "%%~fD\jbr"
)
for /d %%D in ("%ProgramFiles%\Java\jdk*") do (
    if not defined ENCONTRADO call :probar "%%~fD"
)
for /d %%D in ("%ProgramFiles%\Microsoft\jdk*") do (
    if not defined ENCONTRADO call :probar "%%~fD"
)
for /d %%D in ("%ProgramFiles%\Eclipse Adoptium\jdk*") do (
    if not defined ENCONTRADO call :probar "%%~fD"
)

:fin
endlocal & set "JAVA_HOME=%ENCONTRADO%"
exit /b 0

:probar
rem %~1 = carpeta candidata. Se acepta si existe bin\java.exe y es Java 21 o superior.
if "%~1"=="" exit /b 0
if not exist "%~1\bin\java.exe" exit /b 0
set "MAYOR="
rem "call" evita que cmd quite las comillas de la ruta cuando tiene espacios (Program Files)
for /f "tokens=3" %%V in ('call "%~1\bin\java.exe" -version 2^>^&1 ^| findstr /i "version"') do (
    if not defined MAYOR set "MAYOR=%%~V"
)
if not defined MAYOR exit /b 0
for /f "delims=." %%M in ("!MAYOR!") do set "MAYOR=%%M"
set "ES_NUMERO="
for /f "delims=0123456789" %%X in ("!MAYOR!") do set "ES_NUMERO=no"
if defined ES_NUMERO exit /b 0
if !MAYOR! GEQ 21 set "ENCONTRADO=%~1"
exit /b 0
