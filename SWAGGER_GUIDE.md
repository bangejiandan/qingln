# 青鹿情侣纪念册 - Swagger API文档使用指南

## 简介

青鹿情侣纪念册后端API已完成Swagger配置，提供了完整的在线API文档和测试功能。

## 访问方式

### 本地开发环境

- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **API文档JSON**: http://localhost:8080/api/v3/api-docs

### API基础路径

- 所有API接口都有统一前缀: `/api`
- 例如: `http://localhost:8080/api/user/login`

## 快速开始

### 1. 启动后端服务

```bash
cd backend
mvn spring-boot:run
```

### 2. 访问Swagger UI

在浏览器中打开: http://localhost:8080/api/swagger-ui.html

### 3. 测试API接口

#### 步骤一：测试健康检查（无需认证）

1. 展开 "系统健康检查" 接口组
2. 点击 "GET /api/health/check"
3. 点击 "Try it out"
4. 点击 "Execute"
5. 查看返回结果

#### 步骤二：用户注册

1. 展开 "用户管理" 接口组
2. 点击 "POST /api/user/register"
3. 点击 "Try it out"
4. 输入注册信息：

```json
{
  "username": "testuser",
  "password": "123456",
  "confirmPassword": "123456",
  "email": "test@example.com",
  "nickname": "测试用户",
  "gender": 1
}
```

5. 点击 "Execute"

#### 步骤三：用户登录获取JWT令牌

1. 点击 "POST /api/user/login"
2. 点击 "Try it out"
3. 输入登录信息：

```json
{
  "identifier": "testuser",
  "password": "123456"
}
```

4. 点击 "Execute"
5. 复制返回结果中的 `accessToken`

#### 步骤四：配置JWT认证

1. 点击页面右上角的 "Authorize" 按钮
2. 在弹出的对话框中输入: `Bearer your_jwt_token`
   - 例如: `Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...`
3. 点击 "Authorize"
4. 点击 "Close"

#### 步骤五：测试需要认证的接口

现在你可以测试需要JWT认证的接口，如：

- GET /api/user/{userId} - 获取用户信息
- PUT /api/user/{userId} - 更新用户信息

## API接口分组

### 1. 系统健康检查 (`/api/health`)

- 无需认证即可访问
- 用于检查系统运行状态

### 2. 用户管理 (`/api/user`)

- 注册和登录接口无需认证
- 其他用户管理接口需要JWT认证

## JWT认证说明

### 获取令牌

通过 `/api/user/login` 接口登录成功后，会返回JWT令牌：

```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "tokenType": "Bearer",
    "expiresIn": 604800,
    "user": { ... }
  }
}
```

### 使用令牌

在请求头中添加认证信息：

```
Authorization: Bearer your_jwt_token
```

### Swagger中配置认证

1. 点击右上角 "Authorize" 按钮
2. 输入完整的令牌: `Bearer your_jwt_token`
3. 确认后即可测试需要认证的接口

## 常见问题

### Q1: 无法访问Swagger UI

**解决方案**:

- 确认后端服务已启动
- 检查端口8080是否被占用
- 确认访问地址正确: http://localhost:8080/api/swagger-ui.html

### Q2: JWT令牌认证失败

**解决方案**:

- 确认令牌格式正确，必须包含 "Bearer " 前缀
- 检查令牌是否已过期（默认7天有效期）
- 重新登录获取新令牌

### Q3: 接口返回401未授权

**解决方案**:

- 确认已在Swagger中配置JWT认证
- 检查令牌是否有效
- 确认接口是否需要认证

### Q4: CORS跨域问题

**解决方案**:

- 后端已配置CORS允许所有源访问
- 如有问题，检查SecurityConfig中的CORS配置

## 技术架构

### Swagger技术栈

- **SpringDoc OpenAPI 3.0** - 现代化的Swagger实现
- **OpenAPI 3.0规范** - 业界标准的API文档格式
- **Swagger UI** - 交互式API文档界面

### 配置文件

- **SwaggerConfig.java** - Swagger配置类
- **application.yml** - SpringDoc相关配置
- **SecurityConfig.java** - API安全访问配置

### API响应格式

所有API响应都使用统一格式：

```json
{
  "code": 200,
  "message": "操作成功",
  "data": { ... },
  "timestamp": "2024-08-30T15:30:00"
}
```

## 扩展功能

### 1. 导出API文档

- JSON格式: http://localhost:8080/api/v3/api-docs
- YAML格式: http://localhost:8080/api/v3/api-docs.yaml

### 2. 自定义API分组

可以在Controller类上使用 `@Tag` 注解来分组：

```java
@Tag(name = "用户管理", description = "用户相关接口")
```

### 3. 详细的API描述

使用 `@Operation` 注解提供详细的接口描述：

```java
@Operation(summary = "用户登录", description = "用户登录接口，支持用户名或邮箱登录")
```

## 生产环境配置

在生产环境中，建议：

1. 禁用Swagger UI（设置 `springdoc.swagger-ui.enabled=false`）
2. 限制API文档访问权限
3. 使用HTTPS协议
4. 配置合适的CORS策略

## 总结

青鹿情侣纪念册的Swagger API文档配置已完成，提供了：

- 🎯 **完整的API文档** - 所有接口都有详细描述和示例
- 🔐 **JWT认证支持** - 在Swagger中直接测试需要认证的接口
- 🎨 **美观的界面** - 现代化的Swagger UI界面
- 🚀 **在线测试** - 无需额外工具即可测试所有API
- 📖 **标准化文档** - 符合OpenAPI 3.0规范

现在开发者可以轻松地查看、理解和测试所有后端API接口！
