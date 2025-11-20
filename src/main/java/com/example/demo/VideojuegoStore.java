package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(scanBasePackages = {"com.videojuegostore", "com.example.demo"}, exclude = {DataSourceAutoConfiguration.class})
public class VideojuegoStore {

    public static void main(String[] args) {
        SpringApplication.run(VideojuegoStore.class, args);
    }

}
