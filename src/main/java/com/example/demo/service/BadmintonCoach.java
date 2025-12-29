package com.example.demo.service;

import org.springframework.stereotype.Component;

@Component
public class BadmintonCoach implements Coach{

    @Override
    public String getDailyWorkout(){
        return "Practice your backhand volley for 15 minutes";
    }
}
