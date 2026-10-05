package com.example.springcore;

import com.example.springcore.bean.ex1.Vehicle;
import com.example.springcore.bean.ex2.Animal;
import com.example.springcore.bean.ex3.Car;
import com.example.springcore.bean.ex4.Coffee;
import com.example.springcore.bean.ex4.CoffeeShop;
import com.example.springcore.bean.ex5.Bike;
import com.example.springcore.bean.ex5.Truck;
import com.example.springcore.bean.ex5.TruckEngine;
import com.example.springcore.bean.ex6.MyService;
import com.example.springcore.bean.ex6.UserSession;
import com.example.springcore.config.Config;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        var context = new AnnotationConfigApplicationContext(Config.class);

        System.out.println("-------------------------------------------");
        Vehicle vehicle = context.getBean(Vehicle.class);
        System.out.println(vehicle.getName());

        Vehicle bmw = context.getBean("bmwVehicle", Vehicle.class);
        System.out.println(bmw.getName());

        Vehicle porsche = context.getBean("911", Vehicle.class);
        System.out.println(porsche.getName());

        String helloWorld = context.getBean(String.class);
        System.out.println(helloWorld);

        int random = context.getBean(Integer.class);
        System.out.println(random);

        System.out.println("-------------------------------------------");
        Animal animal = context.getBean(Animal.class);
        animal.makeSound();

        System.out.println("-------------------------------------------");
        Car car = context.getBean(Car.class);
        System.out.println("Car engine: " + car.getEngine());

        System.out.println("-------------------------------------------");
        CoffeeShop coffeeShop = context.getBean(CoffeeShop.class);
        Coffee coffee = coffeeShop.getCoffee();
        System.out.println("Coffee: " + coffee.makeCoffee());

        System.out.println("-------------------------------------------");
        if (context.containsBean("bike")) {
            Bike bike = context.getBean(Bike.class);
            System.out.println("Bike name: " + bike.getName());
        }

        if (context.containsBean("truck-engine")) {
            TruckEngine engine = context.getBean(TruckEngine.class);
            System.out.println("Engine name: " + engine.getName());
        }

        if (context.containsBean("truck")) {
            Truck truck = context.getBean(Truck.class);
            System.out.println("Truck: " + truck.getName());
        }

        // Singleton
        System.out.println("-------------------  Singleton  ------------------------");
        MyService service1 = context.getBean(MyService.class);
        MyService service2 = context.getBean(MyService.class);
        System.out.println("Service1: " + service1.hashCode());
        System.out.println("Service2: " + service2.hashCode());

        // Prototype
        System.out.println("-----------------  Prototype  --------------------------");
        UserSession user1 = context.getBean(UserSession.class);
        UserSession user2 = context.getBean(UserSession.class);
        System.out.println("User1: " + user1.hashCode());
        System.out.println("User2: " + user2.hashCode());
        System.out.println("User1 Id: " + user1.getUserId());
        System.out.println("User2 Id: " + user2.getUserId());

        System.out.println("-------------------------------------------");
        context.close();
    }
}
