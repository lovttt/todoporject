# Simple Todo App

一个基于 Spring Boot 和原生 JavaScript 的简单待办事项应用。

## 技术栈

### 后端
- Spring Boot 3.2.0
- Spring Data JPA
- SQLite 数据库
- Maven

### 前端
- 原生 HTML/CSS/JavaScript
- Fetch API
- 简单的响应式设计

## 项目结构

```
SimpleTodoApp/
├── pom.xml
├── run-backend.sh
├── run-frontend.sh
├── src/
│   └── main/
│       ├── java/com/example/todo/
│       │   ├── TodoApplication.java      # 主启动类
│       │   ├── config/
│       │   │   └── WebConfig.java         # CORS配置
│       │   ├── controller/
│       │   │   └── TodoController.java    # REST控制器
│       │   ├── model/
│       │   │   └── Todo.java              # 实体类
│       │   └── repository/
│       │       └── TodoRepository.java    # 数据仓库
│       └── resources/
│           ├── application.properties     # 应用配置
│           └── static/
│               └── index.html             # 前端页面
└── todo.db                                 # SQLite数据库文件（运行后生成）
```

## 功能特性

### 后端API
- `GET /api/todos` - 获取所有待办事项
- `POST /api/todos` - 创建新待办事项
- `DELETE /api/todos/{id}` - 删除待办事项
- `PUT /api/todos/{id}/toggle` - 切换完成状态

### 前端功能
- 添加新的待办事项
- 查看所有待办事项列表
- 标记待办事项为完成/未完成
- 删除待办事项
- 响应式设计，支持移动端

## 环境要求

- Java 17 或更高版本
- Maven 3.6 或更高版本
- Python 3.x（用于启动前端服务器）

## 快速开始

### 1. 克隆或下载项目

```bash
cd SimpleTodoApp
```

### 2. 启动后端

**方式一：使用启动脚本**
```bash
chmod +x run-backend.sh
./run-backend.sh
```

**方式二：使用Maven**
```bash
mvn spring-boot:run
```

后端将在 `http://localhost:8080` 启动。

### 3. 启动前端

**方式一：使用启动脚本**
```bash
chmod +x run-frontend.sh
./run-frontend.sh
```

**方式二：直接使用Python**
```bash
# 进入前端目录
cd src/main/resources/static

# 使用Python 3启动
python3 -m http.server 3000

# 或使用Python 2启动
python -m SimpleHTTPServer 3000
```

前端将在 `http://localhost:3000` 启动。

### 4. 访问应用

打开浏览器访问：`http://localhost:3000`

## 配置说明

### 数据库配置

数据库配置在 `src/main/resources/application.properties` 中：

```properties
spring.datasource.url=jdbc:sqlite:todo.db
spring.datasource.driver-class-name=org.sqlite.JDBC
spring.jpa.hibernate.ddl-auto=update
```

数据库文件 `todo.db` 会在项目根目录自动创建。

### CORS配置

允许前端从 `http://localhost:3000` 访问后端API，配置在 `WebConfig.java` 中。

如需修改允许的来源，编辑以下配置：

```java
.allowedOrigins("http://localhost:3000")
```

## 开发说明

### 添加新的API端点

1. 在 `TodoController.java` 中添加新的方法
2. 使用相应的注解：`@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`
3. 使用 `TodoRepository` 进行数据操作

### 修改前端页面

编辑 `src/main/resources/static/index.html` 文件。

### 数据库迁移

当前配置使用 `spring.jpa.hibernate.ddl-auto=update`，JPA会自动更新数据库结构。

## 常见问题

### 端口被占用

如果端口8080或3000已被占用，可以在以下文件中修改端口：

- 后端端口：`src/main/resources/application.properties` 中的 `server.port`
- 前端端口：启动脚本中的端口号

### Maven依赖下载慢

配置国内镜像源，编辑 `~/.m2/settings.xml`：

```xml
<mirrors>
    <mirror>
        <id>aliyun</id>
        <mirrorOf>central</mirrorOf>
        <url>https://maven.aliyun.com/repository/public</url>
    </mirror>
</mirrors>
```

### 数据库错误

删除 `todo.db` 文件，重启应用即可重新创建数据库。

## License

MIT License
