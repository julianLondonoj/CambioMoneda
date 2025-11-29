@echo off
setlocal

cd /d "%~dp0"

echo Iniciando aplicacion Spring Boot...

if exist "target\apimonedas-0.0.1-SNAPSHOT.jar" (
    echo Ejecutando JAR existente...
    java -jar target\apimonedas-0.0.1-SNAPSHOT.jar
) else (
    echo Compilando y ejecutando...
    if exist "%MAVEN_HOME%\bin\mvn.cmd" (
        call "%MAVEN_HOME%\bin\mvn.cmd" spring-boot:run
    ) else (
        if exist "%USERPROFILE%\.m2\wrapper\maven-wrapper.jar" (
            java -jar "%USERPROFILE%\.m2\wrapper\maven-wrapper.jar" spring-boot:run
        ) else (
            echo ERROR: Maven no encontrado. Por favor instala Maven o usa: java -jar target\apimonedas-0.0.1-SNAPSHOT.jar
            pause
            exit /b 1
        )
    )
)

pause
