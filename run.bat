@echo off

title Spring Boot API

echo ============================
echo Iniciando API Spring Boot...
echo ============================

call .\mvnw.cmd clean spring-boot:run

pause