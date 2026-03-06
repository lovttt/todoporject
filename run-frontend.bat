@echo off
chcp 65001 >nul
echo ========================================
echo 启动前端服务
echo ========================================
echo.

cd /d "%~dp0\src\main\resources\static"

echo 正在启动 HTTP 服务器...
echo.
echo 访问地址: http://localhost:3000
echo 按 Ctrl+C 停止服务
echo.

python -m http.server 3000

pause
