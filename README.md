# 🏠 宿舍管理系统 (Dormadmin)

一个基于SSM框架的宿舍管理系统，用于高校宿舍的信息化管理。

## 📋 项目简介

本系统实现了宿舍管理的核心业务流程，包括学生信息管理、宿舍分配、宿舍楼管理、缺勤记录、迁出管理等功能。通过B/S架构，为宿舍管理人员提供便捷的操作界面。

## ✨ 功能特性

### 🔐 用户管理
- 系统管理员账户管理
- 登录认证与权限控制

### 👨‍🎓 学生管理
- 学生信息录入与查询
- 学生住宿状态跟踪

### 🏢 宿舍管理
- 宿舍楼信息管理
- 宿舍房间分配
- 住宿信息查询

### 📝 记录管理
- 缺勤记录登记与查询
- 迁出记录管理
- 住宿变动历史

## 🛠️ 技术栈

### 后端技术
- **Java 17** - 编程语言
- **Spring 5.3.x** - 依赖注入和业务逻辑管理
- **Spring MVC 5.3.x** - Web MVC框架
- **MyBatis 3.5.x** - 持久层框架

### 前端技术
- **JSP** - 视图模板
- **JSTL 1.2** - JSP标签库
- **HTML/CSS** - 页面结构与样式

### 数据库与中间件
- **MySQL 8.0** - 关系型数据库
- **C3P0** - 数据库连接池

### 开发工具
- **Maven** - 项目构建管理
- **Lombok** - 简化代码
- **FastJSON** - JSON数据处理

## 📁 项目结构

```
Dormadmin/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── Dorm/
│   │   │       ├── controller/        # 控制器层
│   │   │       │   ├── StudentController.java
│   │   │       │   ├── DormitoryController.java
│   │   │       │   ├── BuildingController.java
│   │   │       │   ├── DormitoryAdminController.java
│   │   │       │   ├── AbsentController.java
│   │   │       │   ├── MoveoutController.java
│   │   │       │   └── AccountController.java
│   │   │       ├── service/           # 服务层
│   │   │       │   ├── impl/          # 服务实现类
│   │   │       │   └── *.java
│   │   │       ├── mapper/            # 数据访问层
│   │   │       │   ├── *.java
│   │   │       │   └── *.xml
│   │   │       ├── entity/            # 实体类
│   │   │       ├── dto/              # 数据传输对象
│   │   │       └── form/             # 表单对象
│   │   ├── resources/
│   │   │   ├── spring.xml            # Spring配置
│   │   │   ├── spring-mvc.xml        # Spring MVC配置
│   │   │   ├── mybatis-config.xml    # MyBatis配置
│   │   │   └── datasource.properties # 数据库连接配置
│   │   └── webapp/
│   │       ├── WEB-INF/web.xml      # Web应用配置
│   │       ├── *.jsp                 # JSP页面
│   │       ├── css/                  # 样式文件
│   │       └── images/               # 图片资源
│   └── test/                         # 测试目录
├── pom.xml                           # Maven配置
└── README.md                         # 项目说明文档
```

## 🚀 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Tomcat 9+

### 数据库配置

1. 创建数据库：

```sql
CREATE DATABASE dormadmin DEFAULT CHARACTER SET utf8mb4;
```

2. 导入数据库脚本（如果有）

3. 修改数据库连接配置 `src/main/resources/datasource.properties`：

```properties
driverName=com.mysql.cj.jdbc.Driver
url=jdbc:mysql://localhost:3306/dormadmin?useSSL=false&serverTimezone=UTC
user=your_username
password=your_password
```

### 编译运行

1. 克隆项目：

```bash
git clone https://github.com/TF49/Dormadmin.git
cd Dormadmin
```

2. 使用Maven编译：

```bash
mvn clean package
```

3. 部署到Tomcat：

- 将生成的WAR文件复制到Tomcat的webapps目录
- 或在IDE中配置Tomcat运行

4. 访问系统：

打开浏览器访问 `http://localhost:8080/Dormadmin`

## 📖 使用说明

### 登录系统

系统管理员账户信息（请根据实际情况修改）：

| 用户名 | 密码 |
|--------|------|
| admin  | admin |

### 主要功能模块

#### 1. 系统管理
- 管理员账户管理
- 系统设置

#### 2. 学生管理
- 添加/编辑/删除学生信息
- 查询学生住宿情况

#### 3. 宿舍管理
- 宿舍楼信息管理
- 宿舍房间分配
- 住宿信息查询

#### 4. 记录管理
- 缺勤记录登记
- 迁出记录管理
- 历史记录查询

## 📊 数据库表结构

主要数据表：

- `student` - 学生信息表
- `dormitory` - 宿舍信息表
- `building` - 宿舍楼信息表
- `dormitory_admin` - 住宿分配表
- `absent` - 缺勤记录表
- `moveout` - 迁出记录表
- `system_admin` - 系统管理员表

## 🔧 开发配置

### IDE配置

推荐使用 IntelliJ IDEA：

1. 导入项目为Maven项目
2. 配置JDK为17
3. 配置Tomcat服务器
4. 设置web目录为 `src/main/webapp`

### 热部署配置

在IDEA中配置热部署，实现代码修改后自动更新。

## 📝 代码规范

- Controller层负责请求处理，不包含业务逻辑
- Service层处理业务逻辑
- Mapper层负责数据库操作
- 使用Lombok简化实体类代码
- 遵循RESTful API设计规范

## 🤝 贡献指南

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交改动 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建 Pull Request

## 📄 许可证

本项目仅用于学习和研究目的。

## 🙏 致谢

- Spring Framework
- MyBatis
- Maven
- JetBrains IDEA

---

⭐ 如果这个项目对你有帮助，请给个Star支持一下！
