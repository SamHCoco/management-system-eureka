package com.samhcoco.managementsystem.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class ManagementSystemEurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ManagementSystemEurekaApplication.class, args);
	}

}
