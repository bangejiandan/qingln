package com.qinglu.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Origin请求头过滤器
 * 用于统一拦截和处理请求中的Origin请求头，支持白名单验证
 *
 * @author qinglu
 * @since 2024-10-15
 */
@Slf4j
@Component
public class OriginFilter implements Filter {

    // 从配置文件读取允许的Origin列表，多个用逗号分隔
    @Value("${cors.allowed-origins:*}")
    private String allowedOriginsConfig;
    
    // 存储允许的Origin集合
    private Set<String> allowedOrigins;
    
    // 是否允许所有Origin
    private boolean allowAllOrigins;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // 初始化允许的Origin集合
        if ("*".equals(allowedOriginsConfig)) {
            allowAllOrigins = true;
            log.info("OriginFilter初始化完成，允许所有Origin请求");
        } else {
            allowAllOrigins = false;
            allowedOrigins = new HashSet<>(Arrays.stream(allowedOriginsConfig.split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList()));
            log.info("OriginFilter初始化完成，允许的Origin列表: {}", allowedOrigins);
        }
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        // 转换为HttpServletRequest以获取请求头
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // 获取Origin请求头
        String origin = httpRequest.getHeader("Origin");
        
        // 记录请求信息
        String method = httpRequest.getMethod();
        String requestURI = httpRequest.getRequestURI();
        
        if (origin != null) {
            log.debug("接收到来自Origin: {}的{}请求，请求URL: {}", origin, method, requestURI);
            
            // 验证Origin是否允许
            if (!isOriginAllowed(origin)) {
                log.warn("拒绝来自不允许的Origin: {}的请求，URL: {}", origin, requestURI);
                httpResponse.setStatus(HttpServletResponse.SC_FORBIDDEN);
                httpResponse.getWriter().write("不允许的Origin请求");
                return;
            }
            
            // 设置响应头中的Access-Control-Allow-Origin
            httpResponse.setHeader("Access-Control-Allow-Origin", origin);
        }
        
        // 继续过滤器链
        chain.doFilter(request, response);
    }
    
    /**
     * 检查Origin是否被允许
     */
    private boolean isOriginAllowed(String origin) {
        if (allowAllOrigins) {
            return true;
        }
        return allowedOrigins.contains(origin);
    }
    
    @Override
    public void destroy() {
        // 过滤器销毁逻辑
        log.info("OriginFilter已销毁");
    }
}