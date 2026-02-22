package com.qinglu.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

/**
 * Swagger API文档配置
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@Configuration
public class SwaggerConfig {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(apiInfo())
                .servers(Arrays.asList(
                        new Server().url("http://localhost:8080").description("本地开发环境"),
                        new Server().url("https://api.qinglu-love.com").description("生产环境")
                ))
                .addSecurityItem(new SecurityRequirement().addList(SECURITY_SCHEME_NAME))
                .components(new Components()
                        .addSecuritySchemes(SECURITY_SCHEME_NAME,
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("JWT认证令牌")
                        )
                );
    }

    private Info apiInfo() {
        return new Info()
                .title("青鹿情侣纪念册 API")
                .description("青鹿情侣纪念册后端API接口文档\n\n" +
                        "## 项目简介\n" +
                        "青鹿情侣纪念册是一个温馨可爱的情侣纪念日网站，帮助情侣们记录和回顾恋爱中的每一个美好时刻。\n\n" +
                        "## 主要功能\n" +
                        "- 👥 **用户管理** - 用户注册、登录、信息管理\n" +
                        "- 📅 **纪念日管理** - 记录重要纪念日，支持重复和提醒\n" +
                        "- 💬 **留言板** - 发布爱的留言，支持点赞和回复\n" +
                        "- 📸 **照片画廊** - 上传和管理美好回忆照片\n" +
                        "- 📖 **爱情故事** - 时间轴展示恋爱历程\n" +
                        "- ⏰ **倒计时** - 显示距离下一个纪念日的时间\n\n" +
                        "## 认证说明\n" +
                        "除了注册和登录接口外，其他接口都需要在请求头中携带JWT令牌：\n" +
                        "```\n" +
                        "Authorization: Bearer your_jwt_token\n" +
                        "```")
                .version("1.0.0")
                .contact(new Contact()
                        .name("青鹿团队")
                        .email("qinglu@example.com")
                        .url("https://github.com/qinglu-love"))
                .license(new License()
                        .name("MIT License")
                        .url("https://opensource.org/licenses/MIT"));
    }
}