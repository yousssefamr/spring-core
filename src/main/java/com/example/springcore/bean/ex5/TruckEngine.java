package com.example.springcore.bean.ex5;

public class TruckEngine {
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "TruckEngine{" +
                "name='" + name + '\'' +
                '}';
    }
}
