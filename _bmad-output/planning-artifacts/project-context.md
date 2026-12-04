# 项目约定（project-context）

> 这是给 AI 的实现约束，不是给人看的说明书。**里面每一条都是“从代码片段里猜不出来”的信息**——写“要写好代码”没有意义，写“不要用 Redux 用 Zustand”才有约束力。
>
> 任何与本文件冲突的 AI 建议，一律以本文件为准；修改本文件须在 `decision-log.md` 留痕。

## 1. 技术栈与版本（冻结，不得升级/替换）

| 层次 | 版本 | 备注 |
|---|---|---|
| JDK | 1.8 | 不得引入 Java 9+ 语法（`var`、`record`、`switch` 表达式） |
| Spring Boot | 2.2.4.RELEASE | 不得升到 2.3+ / 3.x（`javax` → `jakarta` 会全崩） |
| MyBatis-Plus | 3.4.1 | 不得换 JPA/Hibernate |
| MySQL | 8.0 | 驱动 `com.mysql.cj.jdbc.Driver`，库名 `g_work` |
| 连接池 | Druid 1.1.22 | 保持 `spring.datasource.druid` 前缀 |
| 前端 | 原生 HTML + Vue 2 + element-ui | **零构建**，无 npm / webpack / Vue CLI |
| 手势/AR | TensorFlow.js + MobileNetV2、Kivisense / AR.js / three.js | 只调用，不升级、不重训 |

## 2. 实现规则（硬性，AI 必须遵守）

**R1 技术栈冻结**：不得新增上述清单以外的框架；确需新增依赖，先在 `decision-log.md` 记录理由。

**R2 计数禁止读-改-写**：`menu.count` 只能用 `UPDATE menu SET count = count + 1 WHERE id = ?`（或等价的乐观锁）。禁止 `getById` → `setCount(count+1)` → `updateById` 这种写法。

**R3 计数口径 = 累计加入次数**（D-005）：只增不减；**移出订单库不修改 `count`**。需要“当前有多少人持有”时，另加字段，不改本字段语义。

**R4 事务边界在 Service 层**：一次“加入/移出”涉及的写 `urecord`、改 `menu.count`、写/删 `orders` 三步必须在同一个 `@Transactional` 方法内；禁止只在 Controller 里拼。

**R5 唯一约束落在数据库**：`orders` 必须存在 `(menuid, userid)` 唯一索引；应用层的“先查再插”只是友好提示，不能作为唯一保障。

**R6 逻辑删除语义以注解为准**：`@TableLogic(value = "0", delval = "1")` 表示 **0 = 正常、1 = 已删除**。现有部分实体注释写反了，**以注解为准**，不要按注释实现。

**R7 时间字段不手写**：`create_time` / `update_time` 由 `MyMetaObjectHandler` 自动填充（`LocalDateTime`）；实体上必须保留 `@TableField(fill = ...)`，不要在 Service 里 `setCreateTime(now)`。

**R8 主键用雪花 ID**：业务表主键为 `varchar` 雪花字符串（Hutool `IdUtil.createSnowflake`），**不要改成自增 int**，也不要依赖数据库 `AUTO_INCREMENT`。

**R9 统一响应体**：所有接口返回 `R`——成功 `code = 1`，失败 `code = 0` 且 `msg` 非空；未登录统一返回 `R.error("NOTLOGIN")`，不要抛 401 或自定义结构。

**R10 前端零构建**：只允许修改 `src/main/resources/backend/` 下的 HTML / JS / CSS；新增页面照现有写法（`<script>` 内 `new Vue({...})` + element-ui）。**禁止**引入 npm、webpack、Vite、Vue 3、TypeScript。

**R11 不新增外网依赖**：前端资源必须来自 `backend/plugins/`；不得新增 CDN 链接。现有 `index.html` 里的 `unpkg.com` 引用属于历史遗留，改造时应移除并改成本地副本。

**R12 手势/AR 资源只读**：`backend/plugins/` 下的 AR.js、three.js、TensorFlow.js 与 `images/model/*.bin` **不得修改或替换**；降级逻辑只能加在 `userpage/orders/useorders.html` 的页面脚本里。

**R13 数据库变更同步脚本**：任何表结构变更必须同时更新 `db/schema.sql`，并在提交信息或 PR 里写明迁移步骤；不得只改线上库不改脚本。

**R14 并发/事务改动必须带测试**：涉及计数、订单、事务的改动，必须补自动化测试；测试不得依赖外网、短信服务与摄像头。

**R15 不得触碰的资产**：`cook.zip`、`HELP.md`、桌面目录下的毕业论文 `.doc/.pdf` 一律不改；不得把个人数据（真实手机号、密码）写进仓库。

## 3. 目录与分层约定

```
controller → service（接口 + impl）→ mapper → entity
                 ↑
            dto（对外）/ common（R、BaseContext、异常、雪花）
```

- 新增接口放在对应 `*Controller`，保持 `/xxx/page` 分页风格
- 跨表逻辑（如食谱详情带步骤与食材）写在 Service 的 `*With*` 方法里，Controller 只做参数与响应包装
- 前端页面按角色分目录：管理端 `backend/page/`，用户端 `backend/userpage/`

## 4. 提交与产物约定

- 一次提交只做一件事（一个 FR、一个文档、一次修复），提交信息用 `feat/fix/docs/test:` 前缀
- 规划产物统一放 `_bmad-output/planning-artifacts/`，实现产物放 `_bmad-output/implementation-artifacts/`
- 每个故事完成后在 `sprint-status.yaml` 更新状态（draft → ready → in-progress → review → done），**不允许一次性从 draft 跳到 done**

## 5. 与决策日志的关系

本文件是“已经定下来的约束”，`decision-log.md` 是“为什么这样定”。两者冲突时以本文件为准，但必须在决策日志里补一条说明变更原因。
