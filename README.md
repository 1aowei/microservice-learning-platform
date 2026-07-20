# 求知在线

在线教育学习平台，基于 Spring Cloud 微服务架构构建。支持课程订阅、学习进度追踪、问答互动、积分排行榜、优惠券系统等核心业务，具备高并发处理能力。

## 技术栈

| 类别 | 技术 |
|------|------|
| 后端框架 | Spring Boot 2.7.2 + Spring Cloud 2021.0.3 + Spring Cloud Alibaba 2021.0.1.0 |
| API 网关 | Spring Cloud Gateway |
| 持久层 | MyBatis-Plus 3.4.3 + MySQL 8.0 |
| 缓存与分布式锁 | Redis + Redisson |
| 消息队列 | RabbitMQ |
| 服务注册与配置 | Nacos |
| 分布式事务 | Seata 1.5.1 |
| 定时任务 | XXL-Job 2.3.1 |
| 搜索引擎 | Elasticsearch 7.12.1 |
| 对象存储 | 阿里云 OSS + 腾讯云 COS |
| 接口文档 | Swagger 3.0.3 |
| 开发语言 | Java 11 + Lombok |

## 架构设计

```
┌─────────────────────────────────────────────────────────────┐
│                        客户端 (Web/App)                       │
└─────────────────────────┬───────────────────────────────────┘
                          │
                 ┌────────▼────────┐
                 │   tj-gateway    │  API 网关 (Gateway)
                 │   认证 & 路由    │
                 └────────┬────────┘
                          │
        ┌─────────────────┼─────────────────┐
        │                 │                 │
   ┌────▼────┐      ┌────▼────┐      ┌────▼────┐
   │tj-auth  │      │tj-user  │      │tj-course│  ... (共 12 个业务服务)
   │认证授权 │      │用户管理 │      │课程管理 │
   └────┬────┘      └────┬────┘      └────┬────┘
        │                 │                 │
        └─────────────────┼─────────────────┘
                          │
          ┌───────────────┼───────────────┐
          │               │               │
     ┌────▼────┐    ┌────▼────┐    ┌─────▼─────┐
     │  MySQL  │    │  Redis  │    │ RabbitMQ  │
     │  数据库  │    │  缓存   │    │  消息队列  │
     └─────────┘    └─────────┘    └───────────┘
```

- **tj-gateway** — 统一入口，负责请求路由、认证校验
- **tj-auth** — 认证授权中心，基于 JWT + Gateway 全局鉴权
- **业务服务** — 各业务模块独立部署，通过 Feign 通信，Nacos 注册发现
- **中间件集群** — MySQL 持久化、Redis 缓存/分布式锁、RabbitMQ 异步解耦

## 业务模块

1. 我的课表 — 课程订阅与课表展示
2. 学习计划和进度 — 学习路径规划与进度追踪
3. 高并发优化 — 热点业务缓存、分布式锁、MQ 削峰
4. 问答系统 — 课程问答、评论与回复
5. 点赞系统 — 课程/评论点赞与取消
6. 积分系统 — 积分获取、消费与流水记录
7. 排行榜系统 — 实时排行榜（Redis Sorted Set）
8. 优惠卷管理 — 优惠券创建与发放
9. 领取优惠卷 — 用户端优惠券领取
10. 领取优惠卷的优化 — 高并发领券优化
11. 优惠卷使用 — 下单核销优惠券

## 项目结构

```
tjxt/
├── tj-gateway/          # API 网关 (Spring Cloud Gateway)
├── tj-auth/             # 认证授权服务
│   ├── tj-auth-common/      # 公共认证组件
│   ├── tj-auth-gateway-sdk/ # 网关鉴权 SDK
│   ├── tj-auth-resource-sdk/# 资源服务鉴权 SDK
│   └── tj-auth-service/     # 认证服务
├── tj-user/             # 用户服务
├── tj-course/           # 课程服务
├── tj-learning/         # 学习服务（进度、课表）
├── tj-exam/             # 考试服务
├── tj-trade/            # 交易服务
├── tj-pay/              # 支付服务
│   ├── tj-pay-api/
│   ├── tj-pay-domain/
│   └── tj-pay-service/
├── tj-message/          # 消息通知服务
│   ├── tj-message-api/
│   ├── tj-message-domain/
│   └── tj-message-service/
├── tj-media/            # 媒体服务（视频、上传）
├── tj-search/           # 搜索服务 (Elasticsearch)
├── tj-data/             # 数据中心
├── tj-common/           # 公共模块（工具、配置、校验）
└── tj-api/              # 跨服务共享 DTO
```

## 快速开始

### 环境要求

- JDK 11+
- Maven 3.6+
- MySQL 8.0
- Redis 6+
- RabbitMQ 3.8+
- Nacos 2.x

### 启动步骤

```bash
# 1. 克隆项目
git clone <your-repo-url>
cd tjxt

# 2. 安装公共模块
mvn install -pl tj-common

# 3. 编译全部模块
mvn compile

# 4. 按顺序启动服务（每个新终端窗口）
mvn -pl tj-gateway spring-boot:run
mvn -pl tj-auth/tj-auth-service spring-boot:run
mvn -pl tj-user spring-boot:run
# ... 按需启动其他业务服务
```

### 启动顺序建议

```
Nacos → MySQL/Redis/RabbitMQ → tj-gateway → tj-auth → 业务服务
```

## 开发规范

- **持久层：** 尽量使用 MyBatis-Plus LambdaQueryWrapper，减少 XML 硬 SQL
- **代码风格：** 使用 Lombok 简化 POJO，Stream API 处理集合，构造器注入
- **接口文档：** Controller 类添加 `@Api(tags = "...")` 注解
- **Git 工作流：** `dev` 分支开发 → `origin dev` 内网 CI/CD → `github dev:main` 发布展示

## 许可证

Apache License 2.0
