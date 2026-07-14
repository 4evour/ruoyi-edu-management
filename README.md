# 基于若依框架的教务管理系统

本项目基于若依前后端分离框架开发，用于管理学院、专业、班级、教师和学生等基础教务信息。

## 功能模块

- 学院管理：维护学院编号、名称、负责人、联系电话、状态等信息。
- 专业管理：维护专业信息，并关联所属学院。
- 班级管理：维护班级信息，并关联学院、专业和班主任。
- 教师管理：维护教师工号、姓名、所属学院、职称、联系方式和工作状态。
- 学生管理：维护学生学号、姓名、所属学院、专业、班级和学籍状态。

## 技术栈

- 后端：Java 8、Spring Boot、Spring Security、MyBatis、MySQL、Redis
- 前端：Vue 2、Element UI、Axios
- 构建：Maven、npm

## 目录说明

- `ruoyi-admin`：后端启动入口和 Web 控制器。
- `ruoyi-common`：通用工具、注解、常量和导出工具。
- `ruoyi-framework`：登录认证、权限、安全、Redis、Web 配置等框架支撑。
- `ruoyi-system`：系统基础服务和教务业务服务。
- `ruoyi-ui`：前端页面、接口和布局。
- `sql`：数据库基础脚本和教务业务脚本。

## 数据库初始化

建议新建数据库后按以下顺序执行：

1. `sql/ry_20260417.sql`
2. `sql/edu_management.sql`

`edu_management.sql` 会创建教务业务表、初始化演示数据，并写入教务管理菜单。

## 本地运行

后端：

```bash
mvn -pl ruoyi-admin -am spring-boot:run
```

前端：

```bash
cd ruoyi-ui
npm install
npm run dev
```

默认访问地址：

- 前端：http://localhost:8081
- 后端：http://localhost:8080

默认管理员账号以数据库脚本中的初始化用户为准。
