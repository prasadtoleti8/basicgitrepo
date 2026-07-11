package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Basicgitapp2Application {

	public static void main(String[] args) {
		SpringApplication.run(Basicgitapp2Application.class, args);
	}

	
	public void m1() {
		System.out.println("method1 changes added...");
	}

	public void m2() {
		System.out.println("method2 changes added...");
	}

	public void me(){
		System.out.println("method3 changes added...");
	}
	
}
