package com.example.demo.controller;

import com.example.demo.service.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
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
    Coach anotherCoach;

//     constructor injection for required dependencies
    @Autowired
    public DemoController(@Qualifier("cricketCoach") Coach coach, @Qualifier("cricketCoach") Coach newAnotherCoach){
        myCoach = coach;
        anotherCoach = newAnotherCoach;
    }

    @GetMapping("/scope")
    public String checkScope(){
        return "Comparing beans: " + (myCoach == anotherCoach);
    }

    // setter injection for optional dependencies
    // Since we have 2 services implementing Coach interface, use @Qualifier to specify which one
//    @Autowired
//    public void setMyCoach(@Qualifier("cricketCoach") Coach coach){
//        myCoach = coach;
//    }

    @GetMapping("/workout")
    public String dailyWorkout(){
        return myCoach.getDailyWorkout();
    }
}
