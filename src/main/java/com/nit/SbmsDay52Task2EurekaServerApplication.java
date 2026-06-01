package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class SbmsDay52Task2EurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbmsDay52Task2EurekaServerApplication.class, args);
	}

}
