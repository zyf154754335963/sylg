package com.sylg.sylgcommon.config;


import com.sylg.sylgcommon.context.UserContextHolder;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig implements RequestInterceptor {
    @Override
    public void apply(RequestTemplate template) {
        Long userId = UserContextHolder.getUserId();
        if (userId != null) {
            // 将 userId 放入下游请求的 Header 中
            // 注意：网关层也要做类似的逻辑，把 Token 解析出的 userId 塞进 Header
            template.header("UserId", String.valueOf(userId));
        }
    }
}
