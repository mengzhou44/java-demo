package com.example.javademo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Both beans live in one {@code @Configuration} class so Spring registers {@code userHello}
 * before it evaluates {@code defaultHello}. Then {@link ConditionalOnMissingBean} sees the
 * existing {@code userHello} and skips {@code defaultHello}.
 */
@Configuration
class HelloBeansConfig {

    @Bean
    public String userHello() {
        return "Hello, world from user config";
    }

    @Bean
    @ConditionalOnMissingBean(name = "userHello")
    public String defaultHello() {
        return "Hello, World!";
    }
}

@SpringBootApplication
public class BeanDemo {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(BeanDemo.class, args);
        if (context.containsBean("userHello")) {
            System.out.println(context.getBean("userHello", String.class));
        } else {
            System.out.println(context.getBean("defaultHello", String.class));
        }

        System.out.println("defaultHello? " + context.containsBean("defaultHello"));
        System.out.println("userHello? " + context.containsBean("userHello"));

        ConnectionSettings connectionSettings = context.getBean(ConnectionSettings.class);
        System.out.println("connectionString from YAML: " + connectionSettings.getConnectionString());
        System.out.println("connectionTimeout from YAML: " + connectionSettings.getConnectionTimeout());
    }
}
