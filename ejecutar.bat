@echo off
echo Compilando proyecto...
mvn clean compile

echo Ejecutando aplicacion...
mvn spring-boot:run

pause