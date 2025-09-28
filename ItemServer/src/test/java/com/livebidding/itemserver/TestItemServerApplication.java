package com.livebidding.itemserver;

import org.springframework.boot.SpringApplication;

public class TestItemServerApplication {

    public static void main(String[] args) {
        SpringApplication.from(ItemServerApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
