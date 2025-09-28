package com.livebidding.auctionserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// Import this class
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

// Add the 'exclude' property to the annotation
@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})
public class AuctionServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuctionServerApplication.class, args);
    }

}
