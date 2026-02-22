# 青鹿情侣纪念册 API 测试指南

## 🔗 Swagger API 文档访问

启动后端服务后，可通过以下地址访问交互式API文档：

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## 🧪 API 测试步骤

### 1. 系统健康检查

首先验证系统是否正常运行：

```bash
# 健康检查
curl -X GET "http://localhost:8080/api/health/check" \
  -H "accept: application/json"

# 系统信息
curl -X GET "http://localhost:8080/api/health/info" \
  -H "accept: application/json"

# Echo测试
curl -X GET "http://localhost:8080/api/health/echo?message=Hello%20Qinglu!" \
  -H "accept: application/json"
```

### 2. 用户注册

```bash
curl -X POST "http://localhost:8080/api/user/register" \
  -H "accept: application/json" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "qinglu_user",
    "password": "123456",
    "confirmPassword": "123456",
    "email": "user@qinglu-love.com",
    "nickname": "青鹿",
    "phone": "13812345678",
    "gender": 1
  }'
```

### 3. 用户登录

```bash
curl -X POST "http://localhost:8080/api/user/login" \
  -H "accept: application/json" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "qinglu_user",
    "password": "123456",
    "rememberMe": false
  }'
```

登录成功后会返回JWT令牌，格式如下：

```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "accessToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "tokenType": "Bearer",
    "expiresIn": 604800,
    "user": {
      "id": 1,
      "username": "qinglu_user",
      "email": "user@qinglu-love.com",
      "nickname": "青鹿"
    }
  },
  "timestamp": 1693402800000
}
```

### 4. 使用JWT令牌访问受保护的接口

获取JWT令牌后，在后续请求的Header中携带：

```bash
curl -X GET "http://localhost:8080/api/user/1" \
  -H "accept: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## 🔐 Swagger UI 中的认证配置

在Swagger UI界面中使用JWT认证：

1. 打开 Swagger UI: http://localhost:8080/swagger-ui.html
2. 点击页面右上角的 **"Authorize"** 按钮
3. 在弹出的认证对话框中：
   - 选择 **bearerAuth (http, Bearer)**
   - 在 **Value** 字段中输入JWT令牌（不需要加 "Bearer " 前缀）
   - 点击 **"Authorize"**
4. 认证成功后，所有需要认证的接口都会自动携带JWT令牌

## 📋 可用的API接口

### 系统健康检查

- `GET /api/health/check` - 系统健康检查 _(无需认证)_
- `GET /api/health/info` - 获取系统信息 _(无需认证)_
- `GET /api/health/echo` - Echo测试 _(无需认证)_

### 用户管理

- `POST /api/user/register` - 用户注册 _(无需认证)_
- `POST /api/user/login` - 用户登录 _(无需认证)_
- `GET /api/user/check-username` - 检查用户名可用性 _(无需认证)_
- `GET /api/user/check-email` - 检查邮箱可用性 _(无需认证)_
- `GET /api/user/{userId}` - 获取用户信息 _(需要认证)_
- `PUT /api/user/{userId}` - 更新用户信息 _(需要认证)_
- `PUT /api/user/{userId}/password` - 修改密码 _(需要认证)_
- `PUT /api/user/{userId}/avatar` - 上传头像 _(需要认证)_

## 🎯 测试建议

1. **先测试健康检查接口**，确保服务正常运行
2. **注册一个新用户**，验证用户注册流程
3. **使用新用户登录**，获取JWT令牌
4. **在Swagger UI中配置JWT认证**
5. **测试需要认证的接口**，如获取用户信息、更新用户信息等

## 🚨 注意事项

- JWT令牌有效期为7天，过期后需要重新登录
- 密码在存储时会进行加密，不会以明文形式保存
- 用户名和邮箱必须唯一
- 所有接口都返回统一的ApiResult格式
- 建议在生产环境中使用HTTPS协议
