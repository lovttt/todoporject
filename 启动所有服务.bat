@echo off
chcp 65001 >nul
echo ========================================
echo Simple Todo App - 启动所有服务
echo ========================================
echo.
echo 将在新窗口中启动后端和前端服务
echo.

echo [1/2] 启动后端服务...
start "Todo Backend" cmd /k "cd /d %~dp0 && run-backend.bat"
timeout /t 3 /nobreak >nul

echo [2/2] 启动前端服务...
start "Todo Frontend" cmd /k "cd /d %~dp0 && run-frontend.bat"

echo.
echo ========================================
echo 服务启动完成！
echo ========================================
echo.
echo 后端地址: http://localhost:8080
echo 前端地址: http://localhost:3000
echo.
echo 请在浏览器中打开: http://localhost:3000
echo.
echo 按任意键关闭此窗口...
pause >nul
