package com.livebidding.auctionserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})
@ComponentScan(basePackages = {"com.livebidding.auctionserver", "com.livebidding.serviceclients"})

public class AuctionServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuctionServerApplication.class, args);
    }

}
