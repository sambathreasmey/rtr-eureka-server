package com.example.rtreurokaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class RtrEurokaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RtrEurokaServerApplication.class, args);
    }

}
