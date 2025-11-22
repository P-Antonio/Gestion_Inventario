package com.Project.Web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class MyGranProyectoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyGranProyectoApplication.class, args);
	}

}
