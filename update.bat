@echo off

title Spring Boot API - Update

echo ============================
echo Update API Spring Boot...
echo ============================

call .\mvnw.cmd clean install -U

pause