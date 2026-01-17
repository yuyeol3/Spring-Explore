package io.github.yuyeol3.spring_explore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class Driver {
    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(Driver.class, args);
        Car car = context.getBean(Car.class);
        System.out.println(car.getTireBrand());
    }
}
