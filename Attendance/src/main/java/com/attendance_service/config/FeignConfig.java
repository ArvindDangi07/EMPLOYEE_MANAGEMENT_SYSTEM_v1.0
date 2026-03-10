package com.attendance_service.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Configuration
public class FeignConfig {

    @Bean
    public RequestInterceptor requestInterceptor() {

        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate template) {

                ServletRequestAttributes attributes =
                        (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

                if (attributes != null) {

                    HttpServletRequest request = attributes.getRequest();

                    String email = request.getHeader("X-EMAIL");
                    String role = request.getHeader("X-ROLE");

                    if (email != null)
                        template.header("X-EMAIL", email);

                    if (role != null)
                        template.header("X-ROLE", role);
                }
            }
        };
    }
}