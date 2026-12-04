# cook — 食堂点餐与菜品管理系统

一个基于 Spring Boot 的单体 Web 应用，面向食堂/小型餐厅场景：管理员维护菜品与菜单，用户浏览菜单并下单，可提交建议、查看自己的点餐记录。

> 本仓库同时作为《软件项目管理》课程作业（BMAD-Method）的实践载体，规划产物位于 `_bmad-output/`，决策记录见根目录 `decision-log.md`。

## 技术栈

| 层次 | 选型 |
|---|---|
| 语言 | Java 8 |
| 框架 | Spring Boot 2.2.4 |
| 持久层 | MyBatis-Plus 3.4.1 + Druid 连接池 |
| 数据库 | MySQL 8.0（开发库名 `g_work`） |
| 工具库 | Lombok、Hutool、Fastjson、commons-lang |
| 短信 | 阿里云短信 SDK（登录验证码） |
| 前端 | 原生 HTML/JS（`src/main/resources/backend`），含 AR.js / three.js 资源 |

## 功能模块

- **用户端**：手机号 + 验证码登录、浏览菜单、下单/取消、提交建议、查看个人点餐记录
- **管理端**：管理员登录、菜品管理（分类/图片/上下架）、菜单管理（含菜品组合）、订单管理、建议回复
- **AR**：菜单表保留 `arimage` 字段，前端引入 AR.js / three.js，用于菜品 AR 预览（实验中）
- **记录**：`urecord` 表记录用户行为，供统计与审计

## 目录结构

```
cook/
├─ db/
│  ├─ schema.sql          # 建库建表（含 CREATE DATABASE g_work）
│  └─ seed.sql            # 演示数据（菜品/菜单/菜单-菜品关联/菜单动作）
├─ src/main/java/com/it/demo/
│  ├─ controller/         # Admin/Food/Menu/Order/Sug/Urecord/User/Common
│  ├─ service/            # 业务接口与实现
│  ├─ mapper/             # MyBatis-Plus Mapper
│  ├─ entity/             # 实体
│  ├─ dto/                # 传输对象
│  ├─ common/             # 统一响应 R、全局异常、BaseContext、雪花 ID
│  ├─ config/             # MyBatis-Plus、WebMvc 配置
│  └─ filter/             # 登录校验过滤器
├─ src/main/resources/
│  ├─ application.yml     # 端口、数据源、上传路径
│  ├─ templates/          # 模板
│  └─ backend/            # 前端静态资源（含 AR 资源）
└─ pom.xml
```

## 快速开始

### 1. 环境要求

- JDK 8
- Maven 3.6+
- MySQL 8.0（本地或远程均可）

### 2. 初始化数据库

```bash
mysql -uroot -p < db/schema.sql
mysql -uroot -p < db/seed.sql
```

`schema.sql` 会自动创建 `g_work` 库及 9 张表；`seed.sql` 提供菜品/菜单演示数据。

### 3. 修改配置

编辑 `src/main/resources/application.yml`，把数据源改成你本机的账号密码：

```yaml
spring:
  datasource:
    druid:
      url: jdbc:mysql://localhost:3306/g_work?serverTimezone=Asia/Shanghai&useUnicode=true&characterEncoding=utf-8&zeroDateTimeBehavior=convertToNull&useSSL=false&allowPublicKeyRetrieval=true
      username: root
      password: 你的密码
```

图片上传目录（`cook.path`）默认是 `D:\img\`，按需修改并保证目录存在。

### 4. 启动

```bash
mvn spring-boot:run
# 或打包后运行
mvn clean package -DskipTests
java -jar target/cook-0.0.1-SNAPSHOT.jar
```

启动后访问 `http://localhost:8080/`（管理端静态页在 `/backend/` 下）。

### 5. 常用接口

| 方法 | 路径 | 说明 |
|---|---|---|
| POST | `/user/login` / `/user/sendMsg` | 用户登录 / 发送验证码 |
| GET | `/menu/page` | 菜单分页 |
| PUT | `/order?id=` | 下单 |
| DELETE | `/order?id=` | 取消订单 |
| POST | `/sug` | 提交建议 |
| GET | `/order/page` | 订单分页（管理端） |

## 已知问题（待改造）

- `OrderServiceImpl.addOrder()` 中库存处理为 `count = 0; count++;`，**每次下单把库存覆盖为 1**，并未真正扣减，也没有并发保护
- 下单与库存更新**没有事务**，重复下单仅靠“先查再插”，并发下会穿透
- 取消订单的 `count--` 未做下界校验
- 缺少自动化测试与统一的接口文档

以上问题已纳入 BMAD 作业的 PRD / 架构决策范围，改造方案见 `_bmad-output/`。

## AI 使用声明

本项目在开发过程中使用了 AI 编程助手：**DeepSeek Harness（模型 deepseek-flash）**。关键会话记录与决策依据见 `decision-log.md`，规划产物见 `_bmad-output/`。

## License

课程作业项目，仅用于教学。
