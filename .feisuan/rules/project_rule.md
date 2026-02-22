
# 开发规范指南

为保证代码质量、可维护性、安全性与可扩展性，请在开发过程中严格遵循以下规范。

## 一、项目基本信息

- **用户工作目录**：`D:\qinglu\backend`
- **开发者姓名**：phj
- **使用的语言版本**：Java 21
- **构建工具**：Maven
- **SDK 版本**：
  - Spring Boot：3.1.5
  - MyBatis Plus：3.5.4
  - MySQL 驱动：8.0.33
  - Redis Starter：3.1.5
  - RabbitMQ Starter：3.1.5
  - XXL-Job Core：2.4.0
  - JWT：4.4.0
  - Swagger UI：2.2.0

---

## 二、项目目录结构

```
backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── qinglu/
│   │   │           ├── common/
│   │   │           ├── config/
│   │   │           ├── controller/
│   │   │           ├── dto/
│   │   │           │   ├── request/
│   │   │           │   └── response/
│   │   │           ├── entity/
│   │   │           ├── exception/
│   │   │           ├── mapper/
│   │   │           ├── service/
│   │   │           │   └── impl/
│   │   │           └── util/
│   │   └── resources/
│   │       └── mapper/
│   └── test/
│       └── java/
└── pom.xml
```

---

## 三、技术栈要求

- **主框架**：Spring Boot 3.x（基于 JDK 21）
- **核心依赖**：
  - `spring-boot-starter-web`
  - `spring-boot-starter-validation`
  - `spring-boot-starter-security`
  - `spring-boot-starter-data-jpa`
  - `spring-boot-starter-data-redis`
  - `spring-boot-starter-amqp`
  - `mybatis-plus-boot-starter`
  - `mysql-connector-java`
  - `java-jwt`
  - `springdoc-openapi-starter-webmvc-ui`
  - `lombok`

---

## 四、分层架构规范

| 层级        | 职责说明                         | 开发约束与注意事项                                               |
|-------------|----------------------------------|----------------------------------------------------------------|
| **Controller** | 处理 HTTP 请求与响应，定义 API 接口 | 不得直接访问数据库，必须通过 Service 层调用                  |
| **Service**    | 实现业务逻辑、事务管理与数据校验   | 必须通过 Repository 或 Mapper 访问数据库；返回 DTO 而非 Entity（除非必要） |
| **Repository/Mapper** | 数据库访问与持久化操作             | 使用 MyBatis Plus 进行查询优化；避免 N+1 查询问题              |
| **Entity**     | 映射数据库表结构                   | 不得直接返回给前端（需转换为 DTO）；包名统一为 `entity`         |

### 接口与实现分离

- 所有接口实现类需放在接口所在包下的 `impl` 子包中。

---

## 五、安全与性能规范

### 输入校验

- 使用 `@Valid` 和 JSR-303 校验注解（如 `@NotBlank`, `@Size` 等），注意 Java 21 下应使用 Jakarta 包中的注解。
  
- 禁止手动拼接 SQL 字符串，防止 SQL 注入攻击。

### 事务管理

- `@Transactional` 注解仅用于 **Service 层**方法。
- 避免在循环中频繁提交事务，影响性能。

---

## 六、代码风格规范

### 命名规范

| 类型       | 命名方式             | 示例                  |
|------------|----------------------|-----------------------|
| 类名       | UpperCamelCase       | `UserServiceImpl`     |
| 方法/变量  | lowerCamelCase       | `saveUser()`          |
| 常量       | UPPER_SNAKE_CASE     | `MAX_LOGIN_ATTEMPTS`  |

### 注释规范

- 所有类、方法、字段需添加 **Javadoc** 注释，并采用中文描述。

### 类型命名规范（阿里巴巴风格）

| 后缀 | 用途说明                     | 示例         |
|------|------------------------------|--------------|
| DTO  | 数据传输对象                 | `UserDTO`    |
| DO   | 数据库实体对象               | `UserDO`     |
| BO   | 业务逻辑封装对象             | `UserBO`     |
| VO   | 视图展示对象                 | `UserVO`     |
| Query| 查询参数封装对象             | `UserQuery`  |

### 实体类简化工具

- 使用 Lombok 注解替代手动编写 getter/setter/构造方法：
  - `@Data`
  - `@NoArgsConstructor`
  - `@AllArgsConstructor`

---

## 七、扩展性与日志规范

### 接口优先原则

- 所有业务逻辑通过接口定义（如 `UserService`），具体实现放在 `impl` 包中（如 `UserServiceImpl`）。

### 日志记录

- 使用 `@Slf4j` 注解代替 `System.out.println`

---

## 八、编码原则总结

| 原则       | 说明                                       |
|------------|--------------------------------------------|
| **SOLID**  | 高内聚、低耦合，增强可维护性与可扩展性     |
| **DRY**    | 避免重复代码，提高复用性                   |
| **KISS**   | 保持代码简洁易懂                           |
| **YAGNI**  | 不实现当前不需要的功能                     |
| **OWASP**  | 防范常见安全漏洞，如 SQL 注入、XSS 等      |

--- 

## 九、其他通用规则

- 项目所有配置均存储于 `application.yml` 中，包括数据库连接、Redis、RabbitMQ、JWT等关键模块设置。
- Swagger 文档路径默认为 `/swagger-ui.html`，可通过配置文件进行调整。
- 文件上传功能支持指定类型和大小限制，默认保存路径为 `./uploads/`。
- 异常处理机制已集成到全局异常处理器中，便于统一错误反馈。
