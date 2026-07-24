package com.example.SpringResilince;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class SpringResilinceApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringResilinceApplication.class, args);
	}

}
