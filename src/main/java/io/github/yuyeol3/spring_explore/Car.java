package io.github.yuyeol3.spring_explore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {
    Tire tire;

    @Autowired
    public Car(Tire tire) {
        this.tire = tire;
    }


    public String getTireBrand() {
        return "장착된 타이어: " + tire.getBrand();
    }

}
