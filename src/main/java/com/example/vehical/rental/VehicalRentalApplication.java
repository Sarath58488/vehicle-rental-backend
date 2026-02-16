package com.example.vehical.rental;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class VehicalRentalApplication {

	public static void main(String[] args) {
		SpringApplication.run(VehicalRentalApplication.class, args);
	}

}
