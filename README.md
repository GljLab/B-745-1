# 基于用户行为分析的自适应编程学习路径推荐系统

这是一个大学生毕业设计项目，旨在通过分析用户的学习目标和行为，推荐适合的学习路径。系统包含完整的用户注册、登录、信息展示功能。

## 🛠 技术栈
- **Backend**: Java 17, Spring Boot 3, Spring Data JPA
- **Database**: PostgreSQL 15
- **Frontend**: Native HTML5, CSS3, JavaScript (ES6+), WindiCSS (Runtime)
- **Deployment**: Docker Compose & Local Maven

---

## 🚀 启动指南 (Deployment Options)

本项目以**本地开发**和**手动部署**为主，同时也提供 Docker 方案供测试验证。

### 方案一：本地开发模式 (推荐 for Dev)
最适合开发调试及源码修改。

1. **环境准备**:
   - Java JDK 17+
   - Maven 3.6+
   - PostgreSQL 15+ (运行在 localhost:5432)
2. **数据库配置**:
   - 确保本地 Postgres 运行中。
   - 创建数据库 `adaptive_learning`。
   - 确保用户名为 `postgres`，密码为 `postgres` (或修改 `backend/src/main/resources/application.properties`)。
3. **启动后端**:
   ```bash
   cd backend
   mvn spring-boot:run
   ```
4. **访问应用**: 
   - 浏览器打开 [http://localhost:8080](http://localhost:8080)。
   - 管理员: `admin` / `123456`

### 方案二：手动部署模式 (Manual Deploy)
适用于生产环境或无 IDE 环境。

1. **编译打包**:
   ```bash
   cd backend
   mvn package -DskipTests
   ```
2. **运行 Jar 包**:
   ```bash
   java -jar target/adaptive-learning-0.0.1-SNAPSHOT.jar
   ```
3. **访问应用**: 同上。

---

## 🧪 测试方案 (Docker Testing)
为方便快速验证功能完整性，提供了 Docker 镜像一键启动方案。

1. **环境准备**: Docker Desktop。
2. **启动命令**:
   ```bash
   docker compose up --build
   ```
   *注：此模式会自动拉取 PostgreSQL 镜像并构建后端镜像，适合纯黑盒测试。*
3. **访问**: [http://localhost:8080](http://localhost:8080)
   - 管理员: `admin` / `123456`

---

## 📂 项目结构
```
.
├── backend/                # 后端工程
│   ├── Dockerfile          # 后端镜像构建文件
│   └── src/main/resources/static  # 前端静态资源 (HTML/JS/CSS)
├── docker-compose.yml      # 容器编排文件
├── README.md               # 项目文档
└── SELF_TEST.md            # 自测情况说明
```
