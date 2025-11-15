package com.demo.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.demo.application")
public class SaiCollectionServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SaiCollectionServiceApplication.class, args);
	}

}
