# Script para iniciar la aplicacion Spring Boot
Write-Host "Iniciando aplicacion Spring Boot..." -ForegroundColor Green

# Verificar Java
try {
    $javaVersion = java -version 2>&1 | Select-String "version"
    Write-Host "Java encontrado: $javaVersion" -ForegroundColor Cyan
} catch {
    Write-Host "ERROR: Java no encontrado. Por favor instala Java 17 o superior." -ForegroundColor Red
    exit 1
}

# Cambiar al directorio del proyecto
Set-Location $PSScriptRoot

# Verificar si existe el JAR compilado
if (Test-Path "target\apimonedas-0.0.1-SNAPSHOT.jar") {
    Write-Host "Ejecutando JAR compilado..." -ForegroundColor Yellow
    java -jar target\apimonedas-0.0.1-SNAPSHOT.jar
} else {
    Write-Host "No se encontro JAR compilado. Descargando Maven..." -ForegroundColor Yellow
    
    # Descargar Maven si no existe
    if (-not (Test-Path ".mvn\wrapper\maven-wrapper.jar")) {
        Write-Host "Descargando Maven Wrapper..." -ForegroundColor Yellow
        New-Item -ItemType Directory -Force -Path ".mvn\wrapper" | Out-Null
        Invoke-WebRequest -Uri "https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar" -OutFile ".mvn\wrapper\maven-wrapper.jar"
    }
    
    # Ejecutar con Maven
    Write-Host "Compilando y ejecutando con Maven..." -ForegroundColor Yellow
    java -jar .mvn\wrapper\maven-wrapper.jar -Dmaven.multiModuleProjectDirectory=$PWD spring-boot:run
}
