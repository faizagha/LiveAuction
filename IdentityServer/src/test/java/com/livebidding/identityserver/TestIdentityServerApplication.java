package com.livebidding.identityserver;

import org.springframework.boot.SpringApplication;

public class TestIdentityServerApplication {

    public static void main(String[] args) {
        SpringApplication.from(IdentityServerApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
