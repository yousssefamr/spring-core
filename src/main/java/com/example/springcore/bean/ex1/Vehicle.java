package com.example.springcore.bean.ex1;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Vehicle implements InitializingBean, DisposableBean {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("Vehicle is destroying");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("Vehicle has been initialized");
    }
}
