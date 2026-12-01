package com.daily.daytrip_spot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class DaytripSpotApplication {

	public static void main(String[] args) {
		SpringApplication.run(DaytripSpotApplication.class, args);
	}

}