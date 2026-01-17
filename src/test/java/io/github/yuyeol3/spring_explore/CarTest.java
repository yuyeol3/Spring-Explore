package io.github.yuyeol3.spring_explore;


import expert001_01.Car;
import expert001_01.KoreaTire;
import expert001_01.Tire;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarTest {
    @Test
    public void 자동차_장착_타이어브랜드_테스트() {
        Tire tire = new KoreaTire();
        Car car = new Car(tire);
        assertEquals("장착된 타이어: 코리아 타이어", car.getTireBrand());
    }
}
