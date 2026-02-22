# 青鹿情侣纪念册 - 后端服务 🌿💕

青鹿情侣纪念册后端服务，基于Spring Boot 3.1.5构建的现代化Web应用。

## 🛠 技术栈

### 核心框架

- **Spring Boot 3.1.5** - 主框架
- **Spring MVC** - Web框架
- **Spring Security** - 安全框架
- **Spring Data JPA** - 数据访问层

### 数据库相关

- **MySQL 8.0+** - 主数据库
- **MyBatis Plus 3.5.4** - ORM框架
- **Redis** - 缓存数据库

### 消息队列

- **RabbitMQ** - 异步消息处理

### 任务调度

- **XXL-Job 2.4.0** - 分布式任务调度

### 工具库

- **JWT 4.4.0** - 身份认证
- **FastJSON2 2.0.40** - JSON处理
- **SpringDoc OpenAPI 2.2.0** - API文档
- **Lombok** - 代码简化

## 📦 项目结构

```
backend/
├── src/main/java/com/qinglu/
│   ├── QingluBackendApplication.java    # 启动类
│   ├── config/                          # 配置类
│   │   ├── SecurityConfig.java          # Spring Security配置
│   │   └── MybatisPlusConfig.java       # MyBatis Plus配置
│   ├── controller/                      # 控制器层
│   │   └── UserController.java          # 用户控制器
│   ├── service/                         # 服务层
│   │   ├── UserService.java             # 用户服务接口
│   │   └── impl/
│   │       └── UserServiceImpl.java     # 用户服务实现
│   ├── mapper/                          # 数据访问层
│   │   └── UserMapper.java              # 用户Mapper
│   ├── entity/                          # 实体类
│   │   ├── User.java                    # 用户实体
│   │   ├── Anniversary.java             # 纪念日实体
│   │   ├── Message.java                 # 留言实体
│   │   ├── Reply.java                   # 回复实体
│   │   └── Photo.java                   # 照片实体
│   ├── dto/                             # 数据传输对象
│   │   ├── request/                     # 请求DTO
│   │   └── response/                    # 响应DTO
│   ├── common/                          # 通用组件
│   │   └── ApiResult.java               # 统一响应结果
│   └── util/                            # 工具类
│       └── JwtUtil.java                 # JWT工具类
├── src/main/resources/
│   └── application.yml                  # 应用配置文件
└── pom.xml                             # Maven配置文件
```

## 🚀 快速开始

### 环境要求

- **JDK 17+**
- **Maven 3.6+**
- **MySQL 8.0+**
- **Redis 6.0+**
- **RabbitMQ 3.8+** (可选)

### 数据库准备

1. 创建MySQL数据库：

```sql
CREATE DATABASE qinglu_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 配置数据库连接信息 (`application.yml`)：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/qinglu_db?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=GMT%2B8
    username: root
    password: your_password
```

### Redis配置

```yaml
spring:
  data:
    redis:
      host: localhost
      port: 6379
      password: # 如果有密码请填写
```

### 启动服务

```bash
# 1. 克隆项目并进入后端目录
cd backend

# 2. 安装依赖
mvn clean install

# 3. 启动服务
mvn spring-boot:run
```

服务启动后将运行在 `http://localhost:8080`

### API文档

启动服务后，可通过以下地址访问API文档：

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## 📋 主要功能

### 用户管理

- ✅ 用户注册
- ✅ 用户登录 (支持用户名/邮箱)
- ✅ 用户信息管理
- ✅ 密码修改
- ✅ 头像上传
- ✅ JWT身份认证

### 纪念日管理

- 🔄 纪念日CRUD操作
- 🔄 重复纪念日支持
- 🔄 纪念日提醒
- 🔄 倒计时计算

### 留言板功能

- 🔄 留言发布
- 🔄 留言点赞
- 🔄 留言回复
- 🔄 留言管理

### 照片管理

- 🔄 照片上传
- 🔄 照片分类
- 🔄 照片管理
- 🔄 照片浏览统计

## 🔑 主要接口

### 用户相关

- `POST /api/user/register` - 用户注册
- `POST /api/user/login` - 用户登录
- `GET /api/user/{userId}` - 获取用户信息
- `PUT /api/user/{userId}` - 更新用户信息
- `PUT /api/user/{userId}/password` - 修改密码
- `PUT /api/user/{userId}/avatar` - 上传头像
- `GET /api/user/check-username` - 检查用户名可用性
- `GET /api/user/check-email` - 检查邮箱可用性

## 🔧 配置说明

### JWT配置

```yaml
jwt:
  secret: qinglu-love-secret-key-2024 # JWT密钥
  expiration: 604800 # 过期时间(秒) - 7天
```

### 文件上传配置

```yaml
file:
  upload:
    path: ./uploads/ # 上传路径
    max-size: 10MB # 最大文件大小
    allowed-types: jpg,jpeg,png,gif,bmp # 允许的文件类型
```

## 🧪 测试

```bash
# 运行单元测试
mvn test

# 运行集成测试
mvn verify
```

## 📝 开发注意事项

1. **数据库表结构**：项目使用JPA自动创建表结构，首次启动时会自动创建所需的数据表。

2. **跨域配置**：已配置CORS支持前端跨域访问。

3. **安全配置**：使用Spring Security + JWT实现认证授权。

4. **API规范**：统一使用`ApiResult<T>`包装响应结果。

5. **异常处理**：建议添加全局异常处理器统一处理异常。

## 🔄 下一步开发计划

- [ ] 完善纪念日管理功能
- [ ] 实现留言板完整功能
- [ ] 添加照片管理功能
- [ ] 集成文件上传服务
- [ ] 添加消息推送功能
- [ ] 实现定时任务调度
- [ ] 完善API文档
- [ ] 添加单元测试
- [ ] 性能优化

## 📄 许可证

本项目采用 MIT 许可证 - 详情请查看 [LICENSE](LICENSE) 文件。
