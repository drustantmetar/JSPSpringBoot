package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
	    "com.example.demo.controller",
	    "com.example.demo.service",
	    "com.example.demo.dao",
	    "com.example.demo.entity"
	})
public class SpringHello1Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringHello1Application.class, args);
		
		System.out.println("The applicaition is Ready !!!! ");
		}

}
