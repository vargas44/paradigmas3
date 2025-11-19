# Script PowerShell para ejecutar el proyecto VentasDAO
# Busca Java automáticamente y ejecuta la aplicación

Write-Host "Buscando Java..." -ForegroundColor Yellow

$javaExe = $null

# Verificar si Java está en el PATH
try {
    $null = Get-Command java -ErrorAction Stop
    $javaExe = "java"
    Write-Host "Java encontrado en PATH" -ForegroundColor Green
} catch {
    # Buscar en ubicaciones comunes
    $javaPaths = @(
        "C:\Program Files\Java",
        "C:\Program Files (x86)\Java",
        "$env:USERPROFILE\AppData\Local\Programs\Java",
        "C:\Java"
    )
    
    foreach ($basePath in $javaPaths) {
        if (Test-Path $basePath) {
            $jdks = Get-ChildItem $basePath -Directory -ErrorAction SilentlyContinue | 
                    Where-Object { $_.Name -match "jdk|jre" } |
                    Sort-Object Name -Descending
            
            foreach ($jdk in $jdks) {
                $javaPath = Join-Path $jdk.FullName "bin\java.exe"
                if (Test-Path $javaPath) {
                    $javaExe = $javaPath
                    Write-Host "Java encontrado: $javaExe" -ForegroundColor Green
                    break
                }
            }
            
            if ($javaExe) { break }
        }
    }
}

if (-not $javaExe) {
    Write-Host ""
    Write-Host "ERROR: No se pudo encontrar Java instalado." -ForegroundColor Red
    Write-Host ""
    Write-Host "Por favor:" -ForegroundColor Yellow
    Write-Host "1. Instale Java JDK 8 o superior"
    Write-Host "2. Agregue Java al PATH del sistema"
    Write-Host "3. O ejecute el proyecto desde NetBeans"
    Write-Host ""
    Read-Host "Presione Enter para salir"
    exit 1
}

Write-Host ""
Write-Host "Ejecutando VentasDAO..." -ForegroundColor Cyan
Write-Host ""

# Cambiar al directorio del proyecto
Set-Location $PSScriptRoot

# Construir el classpath
$classpath = "build\classes;lib\postgresql-42.2.16.jar;lib\jcalendar-1.4.jar"

# Ejecutar la aplicación
try {
    & $javaExe -cp $classpath ventasdao.ui.Principal
    
    if ($LASTEXITCODE -ne 0) {
        Write-Host ""
        Write-Host "ERROR al ejecutar la aplicación." -ForegroundColor Red
        Write-Host "Verifique que:" -ForegroundColor Yellow
        Write-Host "- La base de datos PostgreSQL esté corriendo"
        Write-Host "- La base de datos 'ventas' exista"
        Write-Host "- Las credenciales en Conexion.java sean correctas"
        Write-Host ""
        Read-Host "Presione Enter para salir"
    }
} catch {
    Write-Host ""
    Write-Host "ERROR: $($_.Exception.Message)" -ForegroundColor Red
    Write-Host ""
    Read-Host "Presione Enter para salir"
    exit 1
}

