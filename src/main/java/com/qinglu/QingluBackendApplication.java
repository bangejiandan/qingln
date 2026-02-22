package com.qinglu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 青鹿情侣纪念册后端应用启动类
 * 
 * @author qinglu
 * @since 2024-08-30
 */
@SpringBootApplication
@EnableAsync
@EnableScheduling
public class QingluBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(QingluBackendApplication.class, args);
        System.out.println("🌿💕 青鹿情侣纪念册后端服务启动成功！");
    } 
}