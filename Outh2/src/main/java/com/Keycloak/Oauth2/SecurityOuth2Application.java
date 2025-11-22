package com.Keycloak.Oauth2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SecurityOuth2Application {

	public static void main(String[] args) {
		SpringApplication.run(SecurityOuth2Application.class, args);
	}

}
