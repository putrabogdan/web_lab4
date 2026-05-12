package com.example.lab2;

import com.example.binance.BinanceWebSocketTickerStreamClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableScheduling;

@ComponentScan(basePackages = {"com.example"})
@SpringBootApplication
@EnableScheduling
public class Lab4Application {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(Lab4Application.class, args);
        BinanceWebSocketTickerStreamClient webSocketClient = context.getBean(BinanceWebSocketTickerStreamClient.class);
        webSocketClient.connect();
    }

}
