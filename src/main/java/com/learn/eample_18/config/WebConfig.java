package com.learn.eample_18.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/home").setViewName("home.html");
        registry.addViewController("/courses").setViewName("courses");
     //   registry.addViewController("/contact").setViewName("contact.html");
        registry.addViewController("/about").setViewName("about.html");


    }
}
