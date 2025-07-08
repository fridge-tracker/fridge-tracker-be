package com.fridgetracker.fridgetrackerbe;

import org.springframework.boot.SpringApplication;

public class TestFridgeTrackerBeApplication {

    public static void main(String[] args) {
        SpringApplication.from(FridgeTrackerBeApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
