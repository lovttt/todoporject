@echo off
chcp 65001 >nul
echo ========================================
echo 启动 Spring Boot 后端服务
echo ========================================
echo.

cd /d "%~dp0"

echo 正在启动应用...
echo.
echo 访问地址: http://localhost:8080
echo 按 Ctrl+C 停止服务
echo.

call mvn spring-boot:run

pause
