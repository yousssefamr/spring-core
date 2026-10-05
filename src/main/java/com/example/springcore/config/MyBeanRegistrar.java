package com.example.springcore.config;

import com.example.springcore.bean.ex5.Bike;
import com.example.springcore.bean.ex5.Truck;
import com.example.springcore.bean.ex5.TruckEngine;
import org.springframework.beans.factory.BeanRegistrar;
import org.springframework.beans.factory.BeanRegistry;
import org.springframework.core.env.Environment;

import java.util.Random;

public class MyBeanRegistrar implements BeanRegistrar {
    @Override
    public void register(BeanRegistry registry, Environment env) {
        boolean isBike = new Random().nextInt(2) > 0;
        System.out.println("Bike initialization: " + isBike);

        if (isBike) {
            registry.registerBean("bike", Bike.class);
        } else {
            registry.registerBean("truck-engine", TruckEngine.class,
                    spec -> spec.supplier(_ -> {
                                TruckEngine engine = new TruckEngine();
                                engine.setName("V4");
                                return engine;
                            }
                    )
            );

            registry.registerBean("truck", Truck.class,
                    spec -> spec.supplier(
                            ctx -> {
                                TruckEngine engine = ctx.bean(TruckEngine.class);
                                Truck truck = new Truck(engine);
                                truck.setName("Constructive Truck");
                                return truck;
                            }
                    )
            );
        }

    }
}
