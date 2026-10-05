package com.example.springcore.bean.ex2;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class Animal {

    public void makeSound() {
        System.out.println("Animal is making sound");
    }

    @PostConstruct
    public void init() {
        System.out.println("Animal is initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Animal is destroyed");
    }

}
