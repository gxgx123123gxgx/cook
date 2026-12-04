# cook — AR+智能厨房辅助系统

面向家庭烹饪场景的辅助系统：用户挑选食谱、按步骤做菜；**双手沾着面粉时用手势翻步骤**、用语音听步骤、扫二维码用 AR 找食材放在哪里。

> 本仓库同时作为《软件项目管理》课程作业（BMAD-Method）的实践载体，规划产物位于 `_bmad-output/`，决策记录见根目录 `decision-log.md`。

## 技术栈

| 层次 | 选型 |
|---|---|
| 语言 | Java 8 |
| 后端框架 | Spring Boot 2.2.4 |
| 持久层 | MyBatis-Plus 3.4.1 + Druid 连接池 |
| 数据库 | MySQL 8.0（开发库名 `g_work`） |
| 前端 | 原生 HTML + Vue 2（运行时来自本地 `plugins/vue.js`，零构建；管理端为 iframe 结构） |
| 手势识别 | TensorFlow.js + MobileNetV2 |
| AR | Kivisense / AR.js / three.js |
| 工具库 | Lombok、Hutool、Fastjson、commons-lang |
| 短信 | 阿里云短信 SDK（登录验证码） |

## 功能模块

- **用户端**：手机号 + 验证码登录、浏览与选择食谱、把食谱**加入订单库**（待做清单）、**使用食谱**（手势翻步骤 + 语音播报 + 扫码 AR 找食材）、浏览记录、留言
- **管理端**：管理员登录、用户管理、**食材管理**、**食谱管理**（含步骤与食材关联）、留言回复、浏览记录管理、订单库明细管理
- **手势与 AR**：手势识别控制步骤前进/后退；扫描二维码进入 AR 视图，查看食材方位与信息
- **记录**：`urecord` 表记录用户操作，供管理员审计

> 术语说明：`food` = 食材，`menu` = 食谱，`menuaction` = 食谱步骤，`menufood` = 食谱-食材关联，`orders` = 用户订单库（非交易订单）。

## 目录结构

```
cook/
├─ db/
│  ├─ schema.sql          # 建库建表（含 CREATE DATABASE g_work）
│  └─ seed.sql            # 演示数据（食材/食谱/关联/步骤）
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
│  └─ backend/            # 前端静态资源（含 AR.js / three.js 与手势模型）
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

`schema.sql` 会自动创建 `g_work` 库及 9 张表；`seed.sql` 提供食材、食谱、关联与步骤的演示数据。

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
| GET | `/menu/page` | 食谱分页 |
| GET | `/menu/{id}` | 食谱详情（含步骤与食材） |
| PUT | `/order?id=` | 加入订单库 |
| DELETE | `/order?id=` | 移出订单库 |
| POST | `/sug` | 提交留言 |
| GET | `/order/page` | 订单库分页（管理端） |

## 已知问题（待改造）

- `OrderServiceImpl.addOrder()` 中 `menu.count` 采用 `int count = 0; count++;` 的**覆盖式赋值**，每次加入订单库都被写成 1，历史计数丢失，并非原子累加
- 一次“加入订单库”包含**写操作记录 + 更新计数 + 写订单**三步，**没有事务**，中途失败会产生不一致
- 重复加入仅靠“先查再插”，`orders` 表**没有 `(menuid, userid)` 唯一约束**，并发下同一食谱可重复进入订单库
- 移出订单库时 `count--` 未做下界校验，可能为负
- 食谱步骤与食材关联更新时，正在使用食谱的用户可能读到半更新状态
- 缺少自动化测试；手势/AR 识别失败时没有明确的降级路径

以上问题已纳入 BMAD 作业的 PRD / 架构决策范围，改造方案见 `_bmad-output/`。

## AI 使用声明

本项目在开发过程中使用了 AI 编程助手：**DeepSeek Harness（模型 deepseek-flash）**。关键会话记录与决策依据见 `decision-log.md`，规划产物见 `_bmad-output/`。

## License

课程作业项目，仅用于教学。
