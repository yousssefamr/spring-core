package com.example.springcore.bean.ex5;

public class Truck {
    private final TruckEngine engine;

    public Truck(TruckEngine engine) {
        this.engine = engine;
    }

    public String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public TruckEngine getEngine() {
        return engine;
    }
}
