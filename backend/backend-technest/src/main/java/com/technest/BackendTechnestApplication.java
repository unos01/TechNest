package com.technest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;

@SuppressWarnings("deprecation")
@SpringBootApplication
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class BackendTechnestApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendTechnestApplication.class, args);
	}

}
