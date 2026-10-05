package com.example.springcore.bean.ex4;

import org.springframework.stereotype.Component;

@Component("cappuccino")
public class Cappuccino implements Coffee {
    @Override
    public String makeCoffee() {
        return "Cappuccino Coffee";
    }
}
