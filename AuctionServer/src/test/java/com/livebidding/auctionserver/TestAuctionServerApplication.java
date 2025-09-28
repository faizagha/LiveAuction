package com.livebidding.auctionserver;

import org.springframework.boot.SpringApplication;

public class TestAuctionServerApplication {

    public static void main(String[] args) {
        SpringApplication.from(AuctionServerApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
