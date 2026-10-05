package com.example.springcore.bean.ex3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

    @Autowired
    public Car(Engine engine) {
        this.engine = engine;
        System.out.println("Car has been created");
    }

    //    @Autowired
    private final Engine engine;

    public Engine getEngine() {
        return engine;
    }

//    @Autowired
//    public void setEngine(Engine engine) {
//        this.engine = engine;
//    }
}
