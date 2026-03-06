#!/bin/bash

echo "Starting Simple Todo Backend..."
echo "=============================="

# 检查Java是否安装
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed"
    exit 1
fi

# 检查Maven是否安装
if ! command -v mvn &> /dev/null; then
    echo "Error: Maven is not installed"
    exit 1
fi

echo "Building project..."
mvn clean package -DskipTests

if [ $? -ne 0 ]; then
    echo "Error: Build failed"
    exit 1
fi

echo ""
echo "Starting Spring Boot application..."
java -jar target/SimpleTodoApp-1.0.0.jar

# 或者使用Maven直接运行：
# mvn spring-boot:run
