package io.github.yuyeol3.spring_explore;

import org.springframework.stereotype.Component;

@Component
public class AmericaTire implements Tire {
    public String getBrand() {
        return "미국 타이어";
    }
}
