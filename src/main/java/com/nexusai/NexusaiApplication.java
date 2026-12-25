package com.nexusai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@SpringBootApplication
@RestController
public class NexusaiApplication {
	@GetMapping("/api/healthcheck")
	public String healthcheck(){
		return "Running Successfully";
	}
	public static void main(String[] args) {
		SpringApplication.run(NexusaiApplication.class, args);
	}

}
