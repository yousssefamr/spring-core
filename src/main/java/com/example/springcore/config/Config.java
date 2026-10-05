package com.example.springcore.config;

import com.example.springcore.bean.ex1.Vehicle;
import com.example.springcore.bean.ex4.Order;
import com.example.springcore.bean.ex4.Product;
import org.springframework.context.annotation.*;

@Configuration
@Import({AnotherConfig.class, MyBeanRegistrar.class})
@ComponentScan(basePackages = {"com.example.springcore.bean"})
public class Config {

    @Bean(name = "bmwVehicle")
    Vehicle vehicle1() {
        var vehicle = new Vehicle();
        vehicle.setName("BMW");
        return vehicle;
    }

    @Primary
    @Bean(value = "mercedesVehicle")
    Vehicle vehicle2() {
        var vehicle = new Vehicle();
        vehicle.setName("Mercedes");
        return vehicle;
    }

    @Bean({"porscheVehicle", "911"})
    @Description("My favourite car")
    Vehicle vehicle3() {
        var vehicle = new Vehicle();
        vehicle.setName("Porsche");
        return vehicle;
    }

    @Bean
    @DependsOn("product")
    Order order() {
        System.out.println("Order has been created");
        return new Order();
    }

    @Bean
    Product product() {
        System.out.println("Product has been created");
        return new Product();
    }

}
