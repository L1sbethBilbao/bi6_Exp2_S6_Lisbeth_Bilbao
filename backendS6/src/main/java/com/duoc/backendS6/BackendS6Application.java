package com.duoc.backendS6;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.duoc.backendS6.config.JwtProperties;

@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
public class BackendS6Application {

	public static void main(String[] args) {
		SpringApplication.run(BackendS6Application.class, args);
	}

}
