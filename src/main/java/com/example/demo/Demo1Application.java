package com.example.demo;

import com.example.demo.Services.NotificationsManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Demo1Application {

    static void main(String[] args) {
//        SpringApplication.run(Demo1Application.class, args);

        ApplicationContext context = SpringApplication.run(Demo1Application.class, args);
        var orderService = context.getBean(OrderService.class);
        orderService.debitAmount();

        var notificationManager = context.getBean((NotificationsManager.class));
        notificationManager.sendNotification("Hai.. this is Hassan.$haik");


    }

}
