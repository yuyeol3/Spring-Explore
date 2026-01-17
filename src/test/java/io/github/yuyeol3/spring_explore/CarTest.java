package io.github.yuyeol3.spring_explore;



import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;

import static org.junit.jupiter.api.Assertions.*;


@ContextConfiguration("beans.xml")
public class CarTest {

    @Autowired
    Car car;

    @Test
    public void 자동차_코리아타이어_장착_타이어브랜드_테스트() {
        Tire tire = new KoreaTire();
        Car car = new Car();
        car.setTire(tire);
        assertEquals("장착된 타이어: 코리아 타이어", car.getTireBrand());
    }
//    @Test
//    public void 자동차_미국타이어_장착_타이어브랜드_테스트() {
//        Tire tire = new AmericaTire();
//        Car car = new Car();
//        car.setTire(tire);
//        assertEquals("장착된 타이어: 미국 타이어", car.getTireBrand());
//    }
}
