package com.example.springcore.bean.ex3;

import org.springframework.stereotype.Component;

@Component
public class Engine {

    String name;

    public Engine() {
        this.name = "V8";
        System.out.println("Engine has been created");
    }

    @Override
    public String toString() {
        return "Engine{" +
                "name='" + name + '\'' +
                '}';
    }
}
