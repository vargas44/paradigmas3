@echo off
REM Script para ejecutar el proyecto VentasDAO
REM Busca Java automáticamente y ejecuta la aplicación

echo Buscando Java...

REM Buscar Java en ubicaciones comunes
set JAVA_EXE=

REM Verificar si Java está en el PATH
where java >nul 2>&1
if %ERRORLEVEL% == 0 (
    set JAVA_EXE=java
    goto :ejecutar
)

REM Buscar en Program Files
if exist "C:\Program Files\Java" (
    for /d %%i in ("C:\Program Files\Java\*") do (
        if exist "%%i\bin\java.exe" (
            set JAVA_EXE=%%i\bin\java.exe
            goto :ejecutar
        )
    )
)

REM Buscar en Program Files (x86)
if exist "C:\Program Files (x86)\Java" (
    for /d %%i in ("C:\Program Files (x86)\Java\*") do (
        if exist "%%i\bin\java.exe" (
            set JAVA_EXE=%%i\bin\java.exe
            goto :ejecutar
        )
    )
)

REM Si no se encuentra Java
echo.
echo ERROR: No se pudo encontrar Java instalado.
echo.
echo Por favor:
echo 1. Instale Java JDK 8 o superior
echo 2. Agregue Java al PATH del sistema
echo 3. O ejecute el proyecto desde NetBeans
echo.
pause
exit /b 1

:ejecutar
echo Java encontrado: %JAVA_EXE%
echo.
echo Ejecutando VentasDAO...
echo.

cd /d "%~dp0"
"%JAVA_EXE%" -cp "build\classes;lib\postgresql-42.2.16.jar;lib\jcalendar-1.4.jar" ventasdao.ui.Principal

if %ERRORLEVEL% neq 0 (
    echo.
    echo ERROR al ejecutar la aplicación.
    echo Verifique que:
    echo - La base de datos PostgreSQL esté corriendo
    echo - La base de datos 'ventas' exista
    echo - Las credenciales en Conexion.java sean correctas
    echo.
    pause
)

