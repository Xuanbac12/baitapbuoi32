package com.example.baitapBuoi32.bai6.config;

import com.example.baitapBuoi32.bai6.services.GreetingService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class IOCConfig {
    @Bean(name = "myGreetingService")
    public GreetingService greetingService(){
        return new GreetingService();
    }

}
