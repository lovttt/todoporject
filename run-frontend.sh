#!/bin/bash

echo "Starting Simple Todo Frontend..."
echo "================================="

# 检查Python是否安装
if command -v python3 &> /dev/null; then
    echo "Starting HTTP server on port 3000..."
    python3 -m http.server 3000
elif command -v python &> /dev/null; then
    echo "Starting HTTP server on port 3000..."
    python -m http.server 3000
else
    echo "Error: Python is not installed"
    echo "Please install Python to run the frontend"
    exit 1
fi
