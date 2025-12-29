package com.example.demo.controller;

import com.example.demo.service.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @Value("${info.app.name}")
    String name;
    @Value("${info.app.description}")
    String description;

    @GetMapping("/")
    public String hello(){
        return "Hello, It's been a while!!!";
    }

    @GetMapping("/about")
    public String about(){
        return "Name: " + name + "<br>" + "Description: " + description;
    }

    Coach myCoach;

    // constructor injection for required dependencies
//    @Autowired
//    public DemoController(Coach badmintonCoach){
//        myCoach = badmintonCoach;
//    }

    // setter injection for optional dependencies
    @Autowired
    public void setMyCoach(Coach badmintonCoach){
        myCoach = badmintonCoach;
    }

    @GetMapping("/workout")
    public String dailyWorkout(){
        return myCoach.getDailyWorkout();
    }
}
