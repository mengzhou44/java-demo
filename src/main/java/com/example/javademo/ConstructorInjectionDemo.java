package com.example.javademo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

class User {
    private String name;
    private int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

@Configuration
class BeanConfig {

    @Bean
    public User  user() {
        return new User ("Meng", 52);
    }
}


@SpringBootApplication
public class ConstructorInjectionDemo {
     private User user;

     public ConstructorInjectionDemo(User user) {
        this.user = user;
     }


     public void printUser() {
        System.out.println("User: " + user.getName() + " " + user.getAge());
     }

     public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ConstructorInjectionDemo.class, args);
        ConstructorInjectionDemo demo = context.getBean(ConstructorInjectionDemo.class);
        demo.printUser();

        User user = context.getBean(User.class);
        System.out.println("User: " + user.getName() + " " + user.getAge());
     }
}
