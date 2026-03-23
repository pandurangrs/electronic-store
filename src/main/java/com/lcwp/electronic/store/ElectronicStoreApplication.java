package com.lcwp.electronic.store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
@PropertySource(value="classpath:profiles/${spring.profiles.active}/application.properties")
public class ElectronicStoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(ElectronicStoreApplication.class, args);
		
		log.info("Application started successfully...");
		
	}

}
