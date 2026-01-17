package io.github.yuyeol3.spring_explore;

public class Car {
    Tire tire;

    public Car() {
    }

    public void setTire(Tire tire) {
        this.tire = tire;
    }

    public String getTireBrand() {
        return "장착된 타이어: " + tire.getBrand();
    }

}
