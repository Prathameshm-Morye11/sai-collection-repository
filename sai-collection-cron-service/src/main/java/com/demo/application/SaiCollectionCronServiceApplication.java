package com.demo.application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;

import com.demo.application.configuration.ScheduleConfiguration;

@SpringBootApplication
@ComponentScan(basePackages = "com.demo.application")
@ConfigurationProperties(prefix = "com.demo.application")
@Import({ ScheduleConfiguration.class })
@EnableScheduling
public class SaiCollectionCronServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SaiCollectionCronServiceApplication.class, args);
	}
}
