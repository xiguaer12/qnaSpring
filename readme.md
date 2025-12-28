# QnaSpring - Spring Boot 问答社区平台

> 一个基于 **Spring Boot + Thymeleaf** 重构的现代化 JavaWeb 问答社区。
> 本项目演示了如何从传统的 Servlet/JSP 架构迁移至现代化的 Spring MVC 架构，展示了 IOC 依赖注入和 MVC 设计模式的最佳实践。

## 📋 项目简介

**QnaSpring** 是一个轻量级的问答交流平台。用户可以登录系统、查看话题列表、浏览详情、发起新的提问以及回复他人的话题。

项目采用了当下流行的 **毛玻璃 (Glassmorphism)** UI 设计风格，后端完全基于 Spring Boot 生态构建，去除了繁琐的 XML 配置，实现了开箱即用。

## ✨ 核心功能

*   **用户认证**：登录、注销、会话维持（Session）。
*   **安全验证**：
    *   **图形验证码**：后端动态生成的防刷验证码（GDI+绘图）。
    *   **全局拦截器**：基于 `HandlerInterceptor` 实现未登录自动跳转。
*   **社区交互**：
    *   **话题列表**：按时间倒序展示最新话题。
    *   **内容详情**：展示帖子内容及楼主信息。
    *   **评论回复**：支持对帖子进行多条回复。
    *   **发起提问**：富文本（多行文本）发布新话题。
*   **模拟数据**：使用内存结构（Thread-Safe List）模拟数据库，无需安装 MySQL 即可运行。

## 🛠 技术栈

### 后端 (Backend)
*   **核心框架**: Spring Boot 3.x
*   **Web 框架**: Spring MVC
*   **模板引擎**: Thymeleaf
*   **工具库**: Lombok
*   **构建工具**: Maven

### 前端 (Frontend)
*   **HTML5 / CSS3**
*   **UI 风格**: Glassmorphism (CSS Backdrop Filter)
*   **原生 JavaScript** (用于验证码刷新等交互)

## 🏗 架构设计 (MVC & IOC)

本项目严格遵循 **MVC** 设计模式，并充分利用了 Spring 的 **IOC (控制反转)** 特性。

### 1. MVC 分层架构
*   **M (Model)**: `com.qnaspring.model`
    *   定义 `User`, `Post`, `Reply` 等实体类，负责数据的承载。
*   **V (View)**: `src/main/resources/templates`
    *   使用 Thymeleaf 编写 HTML 模板，负责页面的渲染与展示。
*   **C (Controller)**: `com.qnaspring.controller`
    *   `AuthController`: 处理登录、注销、验证码请求。
    *   `PostController`: 处理帖子列表、详情、回复等业务流程。

### 2. IOC 依赖注入
*   **Service 层**: `DataService` 使用 `@Service` 注解注册为 Spring 单例 Bean。
*   **依赖注入**: Controller 不再手动 `new` 业务对象，而是通过 `@Autowired` 自动注入 `DataService`，实现了层与层之间的解耦。

### 3. AOP/拦截器思想
*   使用 `LoginInterceptor` 统一处理权限校验，替代了传统 Servlet 中每个页面重复编写 Session 检查代码的做法。

## 📂 项目结构

```text
src/main/java/com/qnaspring
├── QnaSpringApplication.java       // Spring Boot 启动入口
├── config
│   └── WebConfig.java              // 配置类：注册拦截器
├── controller
│   ├── AuthController.java         // 认证控制器
│   └── PostController.java         // 帖子控制器
├── interceptor
│   └── LoginInterceptor.java       // 登录检查拦截器
├── model                           // 实体类
│   ├── User.java
│   ├── Post.java
│   └── Reply.java
└── service
    └── DataService.java            // 数据服务（模拟数据库操作）
```
## 🚀 快速开始
### 1. 环境准备
JDK 17 或更高版本
Maven 3.6+
### 2. 配置端口
为了确保在 8081 端口运行，请在 src/main/resources/application.properties 文件中添加以下配置：
code
Properties
server.port=8081
### 3. 启动项目
IDE 方式:
打开 src/main/java/com/qnaspring/QnaSpringApplication.java，右键点击 Run。
命令行方式:
在项目根目录下执行：
code
Bash
mvn spring-boot:run
### 4. 访问应用
打开浏览器访问：
👉 http://localhost:8081
🧪 测试账号
系统启动时会自动预置以下账号（数据存储在内存中，重启后重置）：
用户名	密码	角色
admin	123456	管理员
user1	111	普通用户
newbie	123	萌新
