

# 医院管理系统

## 项目简介
本项目是一个功能完善的医院综合管理平台，采用前后端分离架构开发。系统集成了现代医院运营所需的各项核心业务，包括门诊挂号、医生排班、药品管理、患者信息管理等，旨在通过数字化手段提升医院的服务效率和管理水平。

## 技术栈

### 前端技术
*   **核心框架**: Vue3
*   **UI 组件库**: Element Plus
*   **构建工具**: Vite
*   **状态管理**: Pinia / Vuex
*   **权限控制**: Vue Router + Dynamic Route

### 后端技术
*   **核心框架**: Spring Boot 2.5+
*   **安全框架**: Spring Security
*   **认证机制**: JWT (Json Web Token) + Redis Token 管理
*   **数据持久层**: MyBatis Plus
*   **定时任务**: Quartz Scheduler
*   **数据库**: MySQL
*   **缓存**: Redis
*   **API 文档**: Swagger (Knife4j)

## 项目结构

项目主要由前端工程 `hospital-manage-ui` 和后端父工程 `hospital-manage-boot` 组成。

### 后端模块 (hospital-manage-boot)
*   **`hospital-admin`**: 系统管理主模块，包含前端静态资源分发、通用控制器及系统启动类。
*   **`hospital-framework`**: 核心框架层。封装了通用的安全配置 (`SecurityConfig`)、JWT 认证过滤器 (`JwtAuthenticationTokenFilter`)、数据源配置 (`DruidConfig`) 以及全局异常处理。
*   **`hospital-system`**: 业务功能实现层。实现了用户管理 (`SysUser`)、角色管理 (`SysRole`)、菜单权限 (`SysMenu`)、字典数据 (`SysDictData`)、部门科室 (`SysDept`) 等核心系统功能。
*   **`hospital-service`**: 医院业务逻辑层。处理具体的医疗业务数据：
    *   **Medicine**: 药品信息管理
    *   **Registered**: 门诊挂号与就诊单管理
    *   **Schedule**: 医生排班管理
    *   **NumberSource**: 号源管理
*   **`hospital-quartz`**: 定时任务模块，负责调度系统任务并记录执行日志。
*   **`hospital-generator`**: 代码生成器。能够根据数据库表结构自动生成 Controller、Service、Mapper 及前端 Vue 代码，大幅提升开发效率。
*   **`hospital-common`**: 公共组件层。包含通用工具类 (`Utils`)、常量定义 (`Constants`)、异常定义 (`Exception`) 及注解定义 (如 `@Log` 日志注解, `@DataScope` 数据权限注解)。

### 前端模块 (hospital-manage-ui)
基于 Element Plus 组件库构建的管理后台前端，提供完善的界面交互和动态菜单权限加载。

## 核心功能

### 1. 管理员功能
*   **系统用户与权限**: 完整的用户增删改查，角色分配，菜单权限动态加载。
*   **基础数据维护**: 科室（部门）管理、岗位管理、数据字典维护。
*   **医生与药品管理**: 维护医生排班信息和药品基本信息。
*   **系统监控**: 实时监控在线用户状态、操作日志、登录日志、服务运行状态 (CPU/内存)。
*   **代码生成**: 可视化的代码生成配置界面。

### 2. 医生功能
*   **我的排班**: 查看和设置自己的出诊时间。
*   **当天挂号**: 查看当日预约的患者列表。
*   **开立处方**: 为患者填写诊断信息并开具处方/药品处理单。

### 3. 患者功能
*   **预约挂号**: 在线选择科室、医生进行预约。
*   **我的挂号**: 查看历史挂号记录及当前的缴费/就诊状态。
*   **个人信息**: 管理个人资料和修改密码。

## 快速开始

### 环境准备
*   JDK 1.8
*   Maven 3.0+
*   MySQL 5.7+ / 8.0+
*   Redis 3.0+

### 数据库配置
1.  在 MySQL 中创建数据库 `hospital_db`。
2.  执行 `db/hospital_db.sql` 脚本初始化数据库结构和初始数据。

### 后端部署
1.  导入项目到 IDEA 或其他 IDE。
2.  修改 `hospital-manage-boot/hospital-admin/src/main/resources/application-druid.yml` 中的数据库连接配置。
3.  修改 Redis 连接配置。
4.  运行 `RuoYiApplication` 主类启动服务。

### 前端部署
1.  进入 `hospital-manage-ui` 目录。
2.  执行 `npm install` 安装依赖（建议使用 cnpm 镜像加速）。
3.  执行 `npm run dev` 启动开发服务器。

## 在线体验
系统内置了以下测试账号：

| 角色 | 用户名 | 密码 |
| :--- | :--- | :--- |
| 超级管理员 | admin | admin123 |
| 管理员 | manager | 123456 |
| 医生 | doctor | 123456 |
| 患者 | zhangsan | 123456 |

## 许可证

本项目基于 [RuoYi](https://gitee.com/y_project/RuoYi) 开源项目，遵循 MIT 许可证开源协议。请参考项目 LICENSE 文件。