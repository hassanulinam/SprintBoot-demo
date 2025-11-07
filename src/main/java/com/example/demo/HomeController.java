package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

enum DayWeek {
    MON,
    TUES
}

@Controller
public class HomeController {

    @Value("${spring.application.name}")
    private String applicationName;

    @RequestMapping("/")
    public String index() {
        System.out.println(DayWeek.MON);
        System.out.println(DayWeek.TUES);
        System.out.println(applicationName);
        return "index.html";
    }
}
