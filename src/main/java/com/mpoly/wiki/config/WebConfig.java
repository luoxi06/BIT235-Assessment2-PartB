// Name: Huang Chenhang
// Student ID: s1580550

package com.mpoly.wiki.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Registers the login interceptor for the admin area.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final LoginInterceptor loginInterceptor;

    public WebConfig(LoginInterceptor loginInterceptor) {
        this.loginInterceptor = loginInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Everything under /admin needs a signed in admin.
        registry.addInterceptor(loginInterceptor).addPathPatterns("/admin", "/admin/**");
    }
}
