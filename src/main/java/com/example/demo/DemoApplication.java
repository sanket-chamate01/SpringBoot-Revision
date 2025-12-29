package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// by default the @ComponentScan inside @SpringBootApplication will not scan any package outside com.example.demo, so added that package, we'll need this if something is in both the packages
//@SpringBootApplication(scanBasePackages = {"com.example.util", "com.example.demo"})

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
