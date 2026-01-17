package io.github.yuyeol3.spring_explore;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class KoreaTire implements Tire {
    public String getBrand() {
        return "코리아 타이어";
    }

}
